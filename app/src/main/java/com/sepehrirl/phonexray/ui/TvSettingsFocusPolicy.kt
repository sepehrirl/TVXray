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
