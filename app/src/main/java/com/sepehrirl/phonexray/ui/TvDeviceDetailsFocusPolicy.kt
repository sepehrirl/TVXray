package com.sepehrirl.phonexray.ui

internal fun tvDeviceDetailsInitialFocusIndex(selectedSection: Int, sectionCount: Int): Int? =
    if (sectionCount <= 0) null else selectedSection.coerceIn(0, sectionCount - 1)
