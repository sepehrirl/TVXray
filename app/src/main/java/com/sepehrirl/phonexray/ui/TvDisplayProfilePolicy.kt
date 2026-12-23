package com.sepehrirl.phonexray.ui

internal enum class TvDisplayProfile {
    COMPACT,
    HD,
    FULL_HD
}

internal fun tvDisplayProfileForWidthDp(widthDp: Int): TvDisplayProfile = when {
    widthDp >= 1200 -> TvDisplayProfile.FULL_HD
    widthDp >= 800 -> TvDisplayProfile.HD
    else -> TvDisplayProfile.COMPACT
}

internal fun tvDisplayHorizontalPaddingDp(widthDp: Int): Int = when {
    widthDp >= 1200 -> 48
    widthDp >= 800 -> 32
    else -> 20
}

internal fun tvSettingsBottomPaddingDp(isTelevision: Boolean): Int =
    if (isTelevision) 32 else 112

internal fun tvDisplayDetailFocusBorderWidthDp(isTelevision: Boolean, isFocused: Boolean): Int =
    if (isTelevision && isFocused) 3 else 0

internal fun tvDisplayDetailMinimumHeightDp(isTelevision: Boolean): Int =
    if (isTelevision) 72 else 48

internal fun tvDisplayHeroPaddingDp(isTelevision: Boolean): Int =
    if (isTelevision) 28 else 20
