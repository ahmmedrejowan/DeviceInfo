package com.rejowan.deviceinfo

import android.graphics.Color
import android.os.Parcelable
import android.util.SparseArray
import android.view.View
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.rejowan.deviceinfo.utils.ArcProgress
import com.rejowan.deviceinfo.utils.DonutProgress
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith

/**
 * A theme change recreates the screen and restores its saved state into new views, which must
 * keep the new theme's colours.
 */
@RunWith(AndroidJUnit4::class)
class GaugeThemeTest {

    private val context = InstrumentationRegistry.getInstrumentation().targetContext
        .apply { setTheme(R.style.Theme_DeviceInfo) }

    private fun moveState(from: View, to: View) {
        from.id = 1
        to.id = 1
        val state = SparseArray<Parcelable>()
        from.saveHierarchyState(state)
        to.restoreHierarchyState(state)
    }

    @Test
    fun arcGaugeKeepsItsNewColours() {
        val before = ArcProgress(context).apply { textColor = Color.BLACK; progress = 40f }
        val after = ArcProgress(context).apply { textColor = Color.WHITE }

        moveState(before, after)

        assertEquals(Color.WHITE, after.textColor)
        assertEquals(40f, after.progress, 0.01f)
    }

    @Test
    fun donutGaugeKeepsItsNewColours() {
        val before = DonutProgress(context).apply { textColor = Color.BLACK; progress = 40f }
        val after = DonutProgress(context).apply { textColor = Color.WHITE }

        moveState(before, after)

        assertEquals(Color.WHITE, after.textColor)
        assertEquals(40f, after.progress, 0.01f)
    }
}
