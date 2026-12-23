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
