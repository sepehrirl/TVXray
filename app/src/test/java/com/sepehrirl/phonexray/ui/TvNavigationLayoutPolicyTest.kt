package com.sepehrirl.phonexray.ui

import org.junit.Assert.assertEquals
import org.junit.Test

class TvNavigationLayoutPolicyTest {
    @Test
    fun compactTvUsesNarrowerNavigationRail() {
        assertEquals(136, tvNavigationRailWidthDp(widthDp = 720))
    }

    @Test
    fun standardAndWideTvKeepComfortableNavigationRail() {
        assertEquals(156, tvNavigationRailWidthDp(widthDp = 900))
        assertEquals(156, tvNavigationRailWidthDp(widthDp = 1280))
    }

    @Test
    fun contentInsetIncludesRailAndSafeGap() {
        assertEquals(156, tvNavigationContentInsetDp(widthDp = 720))
        assertEquals(176, tvNavigationContentInsetDp(widthDp = 900))
    }

    @Test
    fun toolsMenuStartsAfterRailAndSafeGap() {
        assertEquals(160, tvToolsMenuStartInsetDp(widthDp = 720))
        assertEquals(180, tvToolsMenuStartInsetDp(widthDp = 900))
    }

    @Test
    fun topBarUsesTheSameResponsiveInsetAsPageContent() {
        assertEquals(156, tvNavigationTopBarInsetDp(widthDp = 720))
        assertEquals(176, tvNavigationTopBarInsetDp(widthDp = 900))
        assertEquals(176, tvNavigationTopBarInsetDp(widthDp = 1280))
    }
}
