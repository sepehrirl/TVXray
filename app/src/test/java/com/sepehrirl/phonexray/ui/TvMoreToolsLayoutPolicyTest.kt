package com.sepehrirl.phonexray.ui

import org.junit.Assert.assertEquals
import org.junit.Test

class TvMoreToolsLayoutPolicyTest {
    @Test
    fun compactAndStandardTvWidthsKeepToolCardsInOneColumn() {
        assertEquals(1, tvMoreToolsColumns(widthDp = 720))
        assertEquals(1, tvMoreToolsColumns(widthDp = 900))
        assertEquals(1, tvMoreToolsColumns(widthDp = 1099))
    }

    @Test
    fun wideTvUsesTwoToolColumns() {
        assertEquals(2, tvMoreToolsColumns(widthDp = 1100))
        assertEquals(2, tvMoreToolsColumns(widthDp = 1280))
    }
}
