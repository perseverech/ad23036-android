#!/bin/bash
AVD_NAME="Small_Phone"

# Set up environment variables
export ANDROID_HOME="$HOME/Android/Sdk"
export PATH="$ANDROID_HOME/emulator:$ANDROID_HOME/tools:$ANDROID_HOME/tools/bin:$ANDROID_HOME/platform-tools:$PATH"

# Ensure adb server is running
if ! pgrep -x adb >/dev/null; then
  echo "ADB server not running. Starting..."
  adb start-server
else
  echo "ADB server already running"
fi

# Ensure target emulator is running
is_running=false
for s in $(adb devices | awk '/emulator-/{print $1}'); do
  name=$(adb -s "$s" shell getprop ro.boot.qemu.avd_name 2>/dev/null | tr -d '\r')
  if [ "$name" = "$AVD_NAME" ]; then
    is_running=true
    break
  fi
done
if [ "$is_running" = true ]; then
  echo "$name already running"
else
  echo "Starting $AVD_NAME"
  emulator -avd "$AVD_NAME" >/dev/null 2>&1 &
fi

# Clean previous results to ensure fresh counts
rm -rf app/build/test-results app/build/outputs/androidTest-results

# Rebuild project (print stdout; let stderr pass through normally)
if ! ./gradlew clean build -x test -x lint; then
  echo "Build failed." >&2
  exit 1
fi
# Run Unit Tests (Robolectric) — do not suppress stdout; let stderr pass through
./gradlew :app:testDebugUnitTest --tests "jtm.activity22.MainActivityUnitTest" || true
# Run Instrumentation Tests (Connected Device/Emulator) — do not suppress stdout; let stderr pass through
./gradlew :app:connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=jtm.activity22.MainActivityTest || true

PASSED=0
TOTAL=0

parse_xml() {
    local xml_file=$1
    if [[ -f "$xml_file" ]]; then
        # Extract numeric attribute values with a single grep -oP each
        local tests=$(grep -oPm1 'tests="\K\d+' "$xml_file")
        local failures=$(grep -oPm1 'failures="\K\d+' "$xml_file")
        local errors=$(grep -oPm1 'errors="\K\d+' "$xml_file")
        local skipped=$(grep -oPm1 'skipped="\K\d+' "$xml_file")

        tests=${tests:-0}
        failures=${failures:-0}
        errors=${errors:-0}
        skipped=${skipped:-0}

        PASSED=$((PASSED + tests - failures - errors - skipped))
        TOTAL=$((TOTAL + tests))
    fi
}

# Aggregate test results (unit + instrumentation)
while IFS= read -r file; do
  parse_xml "$file"
done < <(find app/build/test-results app/build/outputs/androidTest-results -type f -name "*.xml" 2>/dev/null)

# Prepare output
sep=$'\t'
project_name=$(basename "$PWD")
timestamp=$(date "+%Y-%m-%d %H:%M:%S")
results="=$PASSED/$TOTAL"
values="$project_name${sep}${results}${sep}${timestamp}"

# Output final results
printf "%s total: %d/%d\n" "$project_name" "$PASSED" "$TOTAL"
printf "%s\n" "$values" >> ../results.txt

# Return non-zero exit code if not all tests passed
if [ "$PASSED" -lt "$TOTAL" ]; then
    exit 1
else
    exit 0
fi

