package com.bekode.app.ui.settings

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class DeviceSupportTest {
    private val text = settingsTestStrings()

    private fun entry(query: String, minSdk: Int) =
        matchingSettingsEntries(query, text).firstOrNull { it.minSdk == minSdk }

    @Test
    fun `unreleased glass controls stay hidden at every Android version`() {
        assertTrue(matchingSettingsEntries("liquid glass", text).isEmpty())
        assertTrue(matchingSettingsEntries("frosted glass", text).isEmpty())
    }

    @Test
    fun `Android 8 sees every newer feature as unavailable but still findable`() {
        for ((query, sdk) in listOf("dynamic color" to 31, "live activities" to 36)) {
            val found = entry(query, sdk)
            assertNotNull("$query should stay searchable", found)
            assertTrue(settingsAvailability(found!!, sdk = 26) is SettingsAvailability.NeedsAndroid)
        }
    }

    @Test
    fun `release names follow the API level`() {
        assertEquals("8.0", androidVersionName(26))
        assertEquals("12", androidVersionName(31))
        assertEquals("13", androidVersionName(33))
        assertEquals("16", androidVersionName(36))
        assertEquals("17", androidVersionName(37))
    }
}
