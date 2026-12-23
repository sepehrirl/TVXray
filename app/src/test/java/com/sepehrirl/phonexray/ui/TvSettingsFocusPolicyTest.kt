package com.sepehrirl.phonexray.ui

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TvSettingsFocusPolicyTest {
    @Test
    fun settingsChoicesEnableRemoteFocusOnTelevision() {
        assertTrue(tvSettingsChoiceFocusEnabled(isTelevision = true))
    }

    @Test
    fun settingsChoicesDoNotEnableTvFocusStylingOnPhone() {
        assertFalse(tvSettingsChoiceFocusEnabled(isTelevision = false))
    }
}
