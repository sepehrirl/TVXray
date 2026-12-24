package com.sepehrirl.phonexray.ui

internal object TvDashboardLayoutPolicy {
    fun heroUsesStackedLayout(widthDp: Int): Boolean = widthDp < 760

    fun metricColumns(widthDp: Int): Int = when {
        widthDp >= 1100 -> 3
        widthDp >= 760 -> 2
        else -> 1
    }

    fun quickAccessColumns(widthDp: Int): Int = if (widthDp >= 1100) 4 else 2

    fun horizontalPaddingDp(widthDp: Int): Int = when {
        widthDp >= 1100 -> 40
        widthDp >= 760 -> 32
        else -> 24
    }
}
