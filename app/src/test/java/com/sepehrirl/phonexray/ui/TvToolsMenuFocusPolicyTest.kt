package com.sepehrirl.phonexray.ui

import androidx.compose.ui.focus.FocusDirection
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TvToolsMenuFocusPolicyTest {
    @Test
    fun televisionRequestsInitialFocusOnlyAfterMenuContentIsComposed() {
        assertTrue(
            tvToolsMenuShouldRequestInitialFocus(
                isTelevision = true,
                visible = true,
                contentComposed = true
            )
        )
    }

    @Test
    fun televisionDoesNotRequestFocusBeforeMenuContentIsComposed() {
        assertFalse(
            tvToolsMenuShouldRequestInitialFocus(
                isTelevision = true,
                visible = true,
                contentComposed = false
            )
        )
    }

    @Test
    fun hiddenToolsMenuDoesNotRequestFocus() {
        assertFalse(
            tvToolsMenuShouldRequestInitialFocus(
                isTelevision = true,
                visible = false,
                contentComposed = true
            )
        )
    }

    @Test
    fun phoneNavigationDoesNotUseTvToolsFocusPolicy() {
        assertFalse(
            tvToolsMenuShouldRequestInitialFocus(
                isTelevision = false,
                visible = true,
                contentComposed = true
            )
        )
    }
    @Test
    fun movingDownAdvancesToTheNextToolWithoutSkippingItems() {
        assertEquals(1, tvToolsMenuNextFocusIndex(0, FocusDirection.Down, 4))
        assertEquals(2, tvToolsMenuNextFocusIndex(1, FocusDirection.Down, 4))
    }

    @Test
    fun movingUpReturnsToThePreviousTool() {
        assertEquals(1, tvToolsMenuNextFocusIndex(2, FocusDirection.Up, 4))
    }

    @Test
    fun verticalMovementStopsAtTheFirstAndLastTool() {
        assertEquals(null, tvToolsMenuNextFocusIndex(0, FocusDirection.Up, 4))
        assertEquals(null, tvToolsMenuNextFocusIndex(3, FocusDirection.Down, 4))
    }

    @Test
    fun invalidFocusIndicesDoNotProduceTargets() {
        assertEquals(null, tvToolsMenuNextFocusIndex(-1, FocusDirection.Down, 4))
        assertEquals(null, tvToolsMenuNextFocusIndex(4, FocusDirection.Up, 4))
        assertEquals(null, tvToolsMenuNextFocusIndex(0, FocusDirection.Down, 0))
    }
}
