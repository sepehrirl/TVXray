package com.sepehrirl.phonexray.ui

internal fun tvSettingsChoiceFocusEnabled(isTelevision: Boolean): Boolean = isTelevision

internal fun tvAiPromptFocusBorderWidthDp(isTelevision: Boolean, isFocused: Boolean): Int =
    if (isTelevision && isFocused) 3 else 0

internal fun tvAiPromptMinimumHeightDp(isTelevision: Boolean): Int =
    if (isTelevision) 72 else 56

internal fun tvAiComposerMinimumHeightDp(isTelevision: Boolean): Int =
    if (isTelevision) 64 else 0

internal fun tvAiSuggestionFocusBorderWidthDp(isTelevision: Boolean, isFocused: Boolean): Int =
    if (isTelevision && isFocused) 3 else 0

internal fun tvAiSuggestionMinimumHeightDp(isTelevision: Boolean): Int =
    if (isTelevision) 64 else 48

internal fun tvSettingsChoiceMinimumHeightDp(isTelevision: Boolean): Int =
    if (isTelevision) 72 else 48

internal fun tvAiSendActionFocusBorderWidthDp(isTelevision: Boolean, isFocused: Boolean): Int =
    if (isTelevision && isFocused) 3 else 0

internal fun tvAiSendActionMinimumSizeDp(isTelevision: Boolean): Int =
    if (isTelevision) 64 else 50

internal fun tvAiJumpActionFocusBorderWidthDp(isTelevision: Boolean, isFocused: Boolean): Int =
    if (isTelevision && isFocused) 3 else 0

internal fun tvAiJumpActionMinimumSizeDp(isTelevision: Boolean): Int =
    if (isTelevision) 64 else 44

internal fun tvSettingsSwitchFocusBorderWidthDp(isTelevision: Boolean, isFocused: Boolean): Int =
    if (isTelevision && isFocused) 3 else 0

internal fun tvSettingsSwitchMinimumHeightDp(isTelevision: Boolean): Int =
    if (isTelevision) 64 else 48

internal fun tvSettingsActionFocusBorderWidthDp(isTelevision: Boolean, isFocused: Boolean): Int =
    if (isTelevision && isFocused) 3 else 0

internal fun tvSettingsActionMinimumHeightDp(isTelevision: Boolean): Int =
    if (isTelevision) 64 else 48

internal fun tvSettingsInitialFocusEnabled(isTelevision: Boolean): Boolean = isTelevision
