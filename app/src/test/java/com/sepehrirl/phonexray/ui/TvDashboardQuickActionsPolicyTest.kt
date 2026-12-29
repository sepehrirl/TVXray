package com.sepehrirl.phonexray.ui

import org.junit.Assert.assertEquals
import org.junit.Test

class TvDashboardQuickActionsPolicyTest {
    @Test
    fun quickActionsExposeMostUsedDiagnosticDestinationsInOrder() {
        assertEquals(listOf(1, 2, 3, 5), tvDashboardQuickActionTabs())
    }
}
