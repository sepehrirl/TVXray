package com.sepehrirl.phonexray.ui

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TvToolsMenuFocusPolicyTest {
    @Test
    fun televisionRequestsInitialFocusWhenToolsMenuOpens() {
        assertTrue(tvToolsMenuShouldRequestInitialFocus(isTelevision = true, visible = true))
    }

    @Test
    fun hiddenToolsMenuDoesNotRequestFocus() {
        assertFalse(tvToolsMenuShouldRequestInitialFocus(isTelevision = true, visible = false))
    }

    @Test
    fun phoneNavigationDoesNotUseTvToolsFocusPolicy() {
        assertFalse(tvToolsMenuShouldRequestInitialFocus(isTelevision = false, visible = true))
    }
}
