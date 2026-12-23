package com.sepehrirl.phonexray.ui

import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.unit.LayoutDirection

internal fun tvToolsMenuShouldReturnToRailOnExit(
    direction: FocusDirection,
    layoutDirection: LayoutDirection
): Boolean = when (layoutDirection) {
    LayoutDirection.Ltr -> direction == FocusDirection.Left
    LayoutDirection.Rtl -> direction == FocusDirection.Right
}

internal fun tvToolsMenuNextFocusIndex(
    currentIndex: Int,
    direction: FocusDirection,
    itemCount: Int
): Int? {
    if (itemCount <= 0 || currentIndex !in 0 until itemCount) return null

    return when (direction) {
        FocusDirection.Down -> (currentIndex + 1).takeIf { it < itemCount }
        FocusDirection.Up -> (currentIndex - 1).takeIf { it >= 0 }
        else -> null
    }
}
