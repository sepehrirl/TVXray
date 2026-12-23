package com.sepehrirl.phonexray.ui

internal object TvDashboardLayoutPolicy {
    fun metricColumns(widthDp: Int): Int = when {
        widthDp >= 1100 -> 3
        widthDp >= 760 -> 2
        else -> 1
    }
}
