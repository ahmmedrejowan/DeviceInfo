package com.rejowan.icons

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class AndroidVersionIconTest {

    @Test
    fun everyApiLevelFrom24To37HasAnEntry() {
        val icons = AndroidVersionIcon()
        (24..37).forEach { assertNotNull("API $it", icons.getVersionByApiLevel(it)) }
    }

    @Test
    fun apiLevelsAreUnique() {
        val levels = AndroidVersionIcon().getVersionList().map { it.apiLevel }
        assertEquals(levels.size, levels.toSet().size)
    }

    @Test
    fun unknownApiLevelReturnsNull() {
        assertNull(AndroidVersionIcon().getVersionByApiLevel(999))
    }
}
