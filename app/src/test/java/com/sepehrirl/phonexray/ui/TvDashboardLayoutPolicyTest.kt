package com.sepehrirl.phonexray.ui

import org.junit.Assert.assertEquals
import org.junit.Test

class TvDashboardLayoutPolicyTest {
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
}
