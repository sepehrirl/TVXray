package com.sepehrirl.phonexray.ui

import org.junit.Assert.assertEquals
import org.junit.Test

class TvAdvancedDiagnosticsLayoutPolicyTest {
    @Test
    fun compactAndStandardTvWidthsKeepAdvancedDiagnosticsInOneColumn() {
        assertEquals(1, tvAdvancedDiagnosticsColumns(widthDp = 720))
        assertEquals(1, tvAdvancedDiagnosticsColumns(widthDp = 900))
        assertEquals(1, tvAdvancedDiagnosticsColumns(widthDp = 1099))
    }

    @Test
    fun wideTvUsesTwoAdvancedDiagnosticsColumns() {
        assertEquals(2, tvAdvancedDiagnosticsColumns(widthDp = 1100))
        assertEquals(2, tvAdvancedDiagnosticsColumns(widthDp = 1280))
    }

    @Test
    fun phoneLayoutRemainsSingleColumn() {
        assertEquals(1, tvAdvancedDiagnosticsColumns(widthDp = 600))
    }
}
