package com.sepehrirl.phonexray.ui

import org.junit.Assert.assertEquals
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

    @Test
    fun aiPromptCardsExposeRemoteFocusAndComfortableTargets() {
        assertEquals(0, tvAiPromptFocusBorderWidthDp(false, true))
        assertEquals(0, tvAiPromptFocusBorderWidthDp(true, false))
        assertEquals(3, tvAiPromptFocusBorderWidthDp(true, true))
        assertEquals(56, tvAiPromptMinimumHeightDp(false))
        assertEquals(72, tvAiPromptMinimumHeightDp(true))
    }

    @Test
    fun aiFollowUpSuggestionsExposeVisibleRemoteFocusAndComfortableTargets() {
        assertEquals(0, tvAiSuggestionFocusBorderWidthDp(false, true))
        assertEquals(0, tvAiSuggestionFocusBorderWidthDp(true, false))
        assertEquals(3, tvAiSuggestionFocusBorderWidthDp(true, true))
        assertEquals(48, tvAiSuggestionMinimumHeightDp(false))
        assertEquals(64, tvAiSuggestionMinimumHeightDp(true))
    }

    @Test
    fun settingsChoicesUseComfortableRemoteTargetsWithoutChangingPhoneLayout() {
        assertEquals(48, tvSettingsChoiceMinimumHeightDp(false))
        assertEquals(72, tvSettingsChoiceMinimumHeightDp(true))
    }

    @Test
    fun aiComposerUsesRemoteFriendlyMinimumHeightOnlyOnTv() {
        assertEquals(0, tvAiComposerMinimumHeightDp(false))
        assertEquals(64, tvAiComposerMinimumHeightDp(true))
    }
    @Test
    fun aiSendActionHasVisibleRemoteFocusAndComfortableTarget() {
        assertEquals(0, tvAiSendActionFocusBorderWidthDp(false, true))
        assertEquals(0, tvAiSendActionFocusBorderWidthDp(true, false))
        assertEquals(3, tvAiSendActionFocusBorderWidthDp(true, true))
        assertEquals(50, tvAiSendActionMinimumSizeDp(false))
        assertEquals(64, tvAiSendActionMinimumSizeDp(true))
    }

    @Test
    fun aiJumpToLatestActionHasVisibleRemoteFocusAndComfortableTarget() {
        assertEquals(0, tvAiJumpActionFocusBorderWidthDp(false, true))
        assertEquals(0, tvAiJumpActionFocusBorderWidthDp(true, false))
        assertEquals(3, tvAiJumpActionFocusBorderWidthDp(true, true))
        assertEquals(44, tvAiJumpActionMinimumSizeDp(false))
        assertEquals(64, tvAiJumpActionMinimumSizeDp(true))
    }

    @Test
    fun settingsSwitchesExposeRemoteFocusAndComfortableTargets() {
        assertEquals(0, tvSettingsSwitchFocusBorderWidthDp(false, true))
        assertEquals(0, tvSettingsSwitchFocusBorderWidthDp(true, false))
        assertEquals(3, tvSettingsSwitchFocusBorderWidthDp(true, true))
        assertEquals(48, tvSettingsSwitchMinimumHeightDp(false))
        assertEquals(64, tvSettingsSwitchMinimumHeightDp(true))
    }

    @Test
    fun settingsActionsExposeRemoteFocusAndComfortableTargets() {
        assertEquals(0, tvSettingsActionFocusBorderWidthDp(false, true))
        assertEquals(0, tvSettingsActionFocusBorderWidthDp(true, false))
        assertEquals(3, tvSettingsActionFocusBorderWidthDp(true, true))
        assertEquals(48, tvSettingsActionMinimumHeightDp(false))
        assertEquals(64, tvSettingsActionMinimumHeightDp(true))
    }

    @Test
    fun settingsInitialFocusIsRequestedOnlyOnTelevision() {
        assertTrue(tvSettingsInitialFocusEnabled(isTelevision = true))
        assertFalse(tvSettingsInitialFocusEnabled(isTelevision = false))
    }

}
