package jtm.activity22

import org.junit.Assert.assertEquals
import org.junit.FixMethodOrder
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.MethodSorters
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [33])
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
class MainActivityUnitTest {

    /**
     * Verify initial RGB values
     */
    @Test
    fun test01InitialColor() {
        createActivity().apply {
            assertEquals(0, getRedBar())
            assertEquals(0, getGreenBar())
            assertEquals(0, getBlueBar())
        }
    }

    /**
     * Test all slider changes
     */
    @Test
    fun test02SliderChanges() {
        createActivity().apply {
            testSlider(::setRedBar, ::getRedBar)
            testSlider(::setGreenBar, ::getGreenBar)
            testSlider(::setBlueBar, ::getBlueBar)
        }
    }

    private fun createActivity(): MainActivity =
        Robolectric.buildActivity(MainActivity::class.java)
            .setup()
            .get()

    private fun testSlider(
        set: (Int) -> Unit,
        get: () -> Int,
        expected: Int = 255
    ) {
        set(expected)
        assertEquals(expected, get())
    }
}