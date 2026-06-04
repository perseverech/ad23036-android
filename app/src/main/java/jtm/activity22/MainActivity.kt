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

val ColorArgbKey: SemanticsPropertyKey<Int> = SemanticsPropertyKey("colorArgb")
var SemanticsPropertyReceiver.colorArgb by ColorArgbKey

class MainActivity : ComponentActivity() {

    private var redState by mutableIntStateOf(0)
    private var greenState by mutableIntStateOf(0)
    private var blueState by mutableIntStateOf(0)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                RGBScreen(
                    redValue = redState,
                    greenValue = greenState,
                    blueValue = blueState,
                    onRedChange = { redState = it },
                    onGreenChange = { greenState = it },
                    onBlueChange = { blueState = it }
                )
            }
        }
    }

    @Composable
    fun RGBScreen(
        redValue: Int,
        greenValue: Int,
        blueValue: Int,
        onRedChange: (Int) -> Unit,
        onGreenChange: (Int) -> Unit,
        onBlueChange: (Int) -> Unit
    ) {
        Scaffold(
            modifier = Modifier.fillMaxSize()
        ) { padding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .testTag("backgroundColor")
                    .background(Color(redValue, greenValue, blueValue))
                    .semantics {
                        colorArgb = android.graphics.Color.argb(255, redValue, greenValue, blueValue)
                    }
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    ColorSlider("redSlider", redValue, onRedChange)
                    ColorSlider("greenSlider", greenValue, onGreenChange)
                    ColorSlider("blueSlider", blueValue, onBlueChange)
                }
            }
        }
    }

    @Composable
    fun ColorSlider(
        tag: String,
        value: Int,
        onValueChange: (Int) -> Unit
    ) {
        Column {
            Slider(
                modifier = Modifier.testTag(tag),
                value = value.toFloat(),
                onValueChange = { onValueChange(it.toInt()) },
                valueRange = 0f..255f
            )
        }
    }

    fun getRedBar(): Int = redState

    fun setRedBar(color: Int) {
        redState = color
    }

    fun getGreenBar(): Int = greenState

    fun setGreenBar(color: Int) {
        greenState = color
    }

    fun getBlueBar(): Int = blueState

    fun setBlueBar(color: Int) {
        blueState = color
    }
}
