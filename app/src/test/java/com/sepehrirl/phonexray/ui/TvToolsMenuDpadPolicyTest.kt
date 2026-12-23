package com.sepehrirl.phonexray.ui

import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.unit.LayoutDirection
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TvToolsMenuDpadPolicyTest {
    @Test
    fun ltrMenuReturnsToNavigationRailWhenMovingLeft() {
        assertTrue(tvToolsMenuShouldReturnToRailOnExit(FocusDirection.Left, LayoutDirection.Ltr))
        assertFalse(tvToolsMenuShouldReturnToRailOnExit(FocusDirection.Right, LayoutDirection.Ltr))
    }

    @Test
    fun rtlMenuReturnsToNavigationRailWhenMovingRight() {
        assertTrue(tvToolsMenuShouldReturnToRailOnExit(FocusDirection.Right, LayoutDirection.Rtl))
        assertFalse(tvToolsMenuShouldReturnToRailOnExit(FocusDirection.Left, LayoutDirection.Rtl))
    }

    @Test
    fun verticalDpadMovementStaysInsideMenuAtItsBoundaries() {
        assertFalse(tvToolsMenuShouldReturnToRailOnExit(FocusDirection.Up, LayoutDirection.Ltr))
        assertFalse(tvToolsMenuShouldReturnToRailOnExit(FocusDirection.Down, LayoutDirection.Ltr))
        assertFalse(tvToolsMenuShouldReturnToRailOnExit(FocusDirection.Up, LayoutDirection.Rtl))
        assertFalse(tvToolsMenuShouldReturnToRailOnExit(FocusDirection.Down, LayoutDirection.Rtl))
    }
}
