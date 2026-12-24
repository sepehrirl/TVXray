package com.sepehrirl.phonexray.ui

internal fun tvNavigationRailWidthDp(widthDp: Int): Int =
    if (widthDp < 800) 136 else 156

internal fun tvNavigationContentInsetDp(widthDp: Int): Int =
    tvNavigationRailWidthDp(widthDp) + 20

internal fun tvToolsMenuStartInsetDp(widthDp: Int): Int =
    tvNavigationRailWidthDp(widthDp) + 24

internal fun tvNavigationTopBarInsetDp(widthDp: Int): Int =
    tvNavigationContentInsetDp(widthDp)
