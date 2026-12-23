package com.sepehrirl.phonexray.ui

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TvDashboardFocusPolicyTest {
    @Test
    fun metricCardsAreFocusableOnTelevision() {
        assertTrue(tvDashboardMetricCardFocusEnabled(isTelevision = true))
    }

    @Test
    fun metricCardsRemainNonFocusableOnPhone() {
        assertFalse(tvDashboardMetricCardFocusEnabled(isTelevision = false))
    }
}
