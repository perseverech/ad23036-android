package jtm.activity22

import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.FixMethodOrder
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.MethodSorters

@RunWith(AndroidJUnit4::class)
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
class MainActivityTest {

    // createAndroidComposeRule launches the activity and provides synchronization with Compose
    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun test01InitSliders() {
        // Verify that sliders with the specified tags exist
        composeTestRule.onNodeWithTag("redSlider").assertExists()
        composeTestRule.onNodeWithTag("greenSlider").assertExists()
        composeTestRule.onNodeWithTag("blueSlider").assertExists()
        // Check initial background color
        composeTestRule.onNodeWithTag("backgroundColor")
            .assert(
                SemanticsMatcher.expectValue(
                    ColorArgbKey,
                    android.graphics.Color.argb(255, 0, 0, 0)
                )
            )
    }

    @Test
    fun test03ChangeSliders() {
        val activity = composeTestRule.activity
        // Set specific values and verify labels update their text
        activity.runOnUiThread {
            activity.setRedBar(255)
            activity.setGreenBar(0)
            activity.setBlueBar(0)
        }
        composeTestRule.onNodeWithTag("backgroundColor")
            .assert(
                SemanticsMatcher.expectValue(
                    ColorArgbKey,
                    android.graphics.Color.argb(255, 255, 0, 0)
                )
            )
        Thread.sleep(200)
        activity.runOnUiThread {
            activity.setRedBar(255)
            activity.setGreenBar(255)
            activity.setBlueBar(0)
        }
        composeTestRule.onNodeWithTag("backgroundColor")
            .assert(
                SemanticsMatcher.expectValue(
                    ColorArgbKey,
                    android.graphics.Color.argb(255, 255, 255, 0)
                )
            )
        Thread.sleep(200)
        activity.runOnUiThread {
            activity.setRedBar(255)
            activity.setGreenBar(255)
            activity.setBlueBar(255)
        }
        composeTestRule.onNodeWithTag("backgroundColor")
            .assert(
                SemanticsMatcher.expectValue(
                    ColorArgbKey,
                    android.graphics.Color.argb(255, 255, 255, 255)
                )
            )
        Thread.sleep(200)
        // Wait for the UI to settle
        composeTestRule.waitForIdle()
    }
}
