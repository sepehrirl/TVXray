package com.sepehrirl.phonexray.ui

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
}
