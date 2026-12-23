package com.rejowan.deviceinfo

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.rejowan.deviceinfo.databases.CpuDatabaseHelper
import org.junit.Test
import org.junit.runner.RunWith
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit

@RunWith(AndroidJUnit4::class)
class CpuDatabaseTest {

    /** The splash screen and the GPU screen both look models up, at the same time. */
    @Test
    fun lookupsCanRunAtTheSameTime() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val helper = CpuDatabaseHelper(context)
        helper.copyDatabaseFromAssets(context)

        val pool = Executors.newFixedThreadPool(8)
        val lookups = List(400) { pool.submit { helper.getCpuDataByModel("SM8550") } }
        lookups.forEach { it.get(30, TimeUnit.SECONDS) }
        pool.shutdown()
    }
}
