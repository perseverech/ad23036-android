package jtm.activity22

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.ui.semantics.SemanticsPropertyKey
import androidx.compose.ui.semantics.SemanticsPropertyReceiver
import androidx.compose.ui.semantics.semantics

// Public semantics key/extension to allow tests to read current background color
val ColorArgbKey: SemanticsPropertyKey<Int> = SemanticsPropertyKey("colorArgb")
var SemanticsPropertyReceiver.colorArgb by ColorArgbKey

/**
 * Main activity of the application that displays color sliders to control the background color
 */
class MainActivity : ComponentActivity() {

    /* TODO
     * declare private variables redState, greenState and blueState
     * to store state of sliders
     * with initial value by mutableStateOf(0) to notify UI when value changes
     * e.g. private var redState by mutableIntStateOf(0) etc.
     */

    /**
     * Initialize activity and set the Compose UI
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState) // Call parent implementation
        setContent {
            MaterialTheme {
                /* TODO
                * initialize RGBScreen and pass values of
                * redState, greenState and blueState and
                * handlers onRedChange, onGreenChange and onBlueChange  e.g.
                * redState, green..., blue...,
                * onRedChange = { redState = it }, onGreen..., onBlue...
                */
            }
        }
    }

    /**
     * Composable function for main screen with color sliders changeable background
     */
    @Composable
    fun RGBScreen(
        redValue: Int, // current red value
        greenValue: Int, // current green value
        blueValue: Int, // current blue value
        onRedChange: (Int) -> Unit, // callback when red changes
        onGreenChange: (Int) -> Unit, // callback when green changes
        onBlueChange: (Int) -> Unit // callback when blue changes
    ) {
        Scaffold(
            modifier = Modifier.fillMaxSize() // Fill entire screen
        ) { padding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .testTag("backgroundColor")
                    .background(Color(redValue, greenValue, blueValue))
                    .semantics { // Expose ARGB color for testing via semantics
                        colorArgb = android.graphics.Color.argb(255, redValue, greenValue, blueValue)
                    }
            ) {
                Column(
                    modifier = Modifier.padding(16.dp) // Add extra padding
                ) {
                    /* TODO
                     * initialize three ColorSlider items for red, green and blue color
                     * e.g. ColorSlider("redSlider", redValue, onRedChange) etc.
                     */
                }
            }
        }
    }


    /**
     * Composable function for a single color slider
     */
    @Composable
    fun ColorSlider(
        tag: String, // Slider tag for tests
        value: Int, // Current slider value
        onValueChange: (Int) -> Unit // Callback when slider changes
    ) {
        Column {
            Slider(
                modifier = Modifier.testTag(tag), // Set tag for testing
                value = value.toFloat(), // Slider works with Float, convert Int → Float
                onValueChange = { onValueChange(it.toInt()) }, // convert slider float to Int
                valueRange = 0f..255f // Range of slider values
            )
        }
    }

    /* -------- JUnit accessor functions (used for testing) --------
     * TODO declare getter and setter functions to get and set values
     * for redState, greenState and blueState
     * e.g.:
     * fun getRedBar(): Int = redState
     *
     * fun setRedBar(color: Int) {
     *   redState = color
     * }
     */

}