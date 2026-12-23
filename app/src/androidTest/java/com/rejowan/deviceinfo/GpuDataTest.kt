package com.rejowan.deviceinfo

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.rejowan.deviceinfo.detailsMVVM.DeviceDetailsRepository
import kotlinx.coroutines.runBlocking
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class GpuDataTest {

    @Test
    fun gpuDataCanBeReadBeforeTheCpuData() = runBlocking {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        DeviceDetailsRepository(context).getGpuData("vendor", "renderer", "version", "shader", "")
    }
}
