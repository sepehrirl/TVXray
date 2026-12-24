package com.sepehrirl.phonexray.ui

import org.junit.Assert.assertEquals
import org.junit.Test

class TvDashboardLayoutPolicyTest {
    @Test
    fun compactHeroStacksStatusAndAssistantCards() {
        assertEquals(true, TvDashboardLayoutPolicy.heroUsesStackedLayout(widthDp = 720))
        assertEquals(true, TvDashboardLayoutPolicy.heroUsesStackedLayout(widthDp = 759))
    }

    @Test
    fun standardAndWideHeroKeepSideBySideCards() {
        assertEquals(false, TvDashboardLayoutPolicy.heroUsesStackedLayout(widthDp = 760))
        assertEquals(false, TvDashboardLayoutPolicy.heroUsesStackedLayout(widthDp = 900))
        assertEquals(false, TvDashboardLayoutPolicy.heroUsesStackedLayout(widthDp = 1280))
    }

    @Test
    fun compactTvWidthUsesComfortableSafeMargins() {
        assertEquals(24, TvDashboardLayoutPolicy.horizontalPaddingDp(widthDp = 720))
    }

    @Test
    fun standardTvWidthUsesBalancedSafeMargins() {
        assertEquals(32, TvDashboardLayoutPolicy.horizontalPaddingDp(widthDp = 900))
    }

    @Test
    fun wideTvWidthUsesExpandedSafeMargins() {
        assertEquals(40, TvDashboardLayoutPolicy.horizontalPaddingDp(widthDp = 1280))
    }

    @Test
    fun compactTvWidthUsesTwoMetricColumns() {
        assertEquals(2, TvDashboardLayoutPolicy.metricColumns(widthDp = 900))
    }

    @Test
    fun wideTvWidthUsesThreeMetricColumns() {
        assertEquals(3, TvDashboardLayoutPolicy.metricColumns(widthDp = 1280))
    }

    @Test
    fun narrowWindowKeepsSingleColumn() {
        assertEquals(1, TvDashboardLayoutPolicy.metricColumns(widthDp = 650))
    }

    @Test
    fun compactTvWidthUsesTwoQuickAccessColumns() {
        assertEquals(2, TvDashboardLayoutPolicy.quickAccessColumns(widthDp = 720))
    }

    @Test
    fun standardTvWidthKeepsQuickAccessInTwoColumns() {
        assertEquals(2, TvDashboardLayoutPolicy.quickAccessColumns(widthDp = 900))
    }

    @Test
    fun wideTvWidthUsesFourQuickAccessColumns() {
        assertEquals(4, TvDashboardLayoutPolicy.quickAccessColumns(widthDp = 1280))
    }
}
