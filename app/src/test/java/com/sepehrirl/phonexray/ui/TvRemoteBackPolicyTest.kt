package com.sepehrirl.phonexray.ui

import org.junit.Assert.assertEquals
import org.junit.Test

class TvRemoteBackPolicyTest {
    @Test
    fun overlayHasHighestBackPriority() {
        assertEquals(
            TvBackAction.DISMISS_OVERLAY,
            tvBackAction(isTelevision = true, overlayVisible = true, toolsExpanded = true, selectedTab = 10)
        )
    }

    @Test
    fun expandedToolsCollapseBeforeLeavingCurrentScreen() {
        assertEquals(
            TvBackAction.COLLAPSE_TOOLS,
            tvBackAction(isTelevision = true, overlayVisible = false, toolsExpanded = true, selectedTab = 4)
        )
    }

    @Test
    fun secondaryScreenReturnsToHome() {
        assertEquals(
            TvBackAction.NAVIGATE_HOME,
            tvBackAction(isTelevision = true, overlayVisible = false, toolsExpanded = false, selectedTab = 10)
        )
    }

    @Test
    fun homeBackDoesNothing() {
        assertEquals(
            TvBackAction.NO_OP,
            tvBackAction(isTelevision = true, overlayVisible = false, toolsExpanded = false, selectedTab = 0)
        )
    }

    @Test
    fun phoneBackBehaviorIsNotIntercepted() {
        assertEquals(
            TvBackAction.NO_OP,
            tvBackAction(isTelevision = false, overlayVisible = true, toolsExpanded = true, selectedTab = 10)
        )
    }
}
