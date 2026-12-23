package com.sepehrirl.phonexray.ui

internal fun tvSecondaryActionFocusBorderWidthDp(isTelevision: Boolean, isFocused: Boolean): Int =
    if (isTelevision && isFocused) 3 else 0

internal fun tvSecondaryActionMinimumHeightDp(isTelevision: Boolean): Int =
    if (isTelevision) 72 else 56

internal fun tvNavigationMenuItemFocusBorderWidthDp(isTelevision: Boolean, isFocused: Boolean): Int =
    if (isTelevision && isFocused) 3 else 0

internal fun tvNavigationMenuItemMinimumHeightDp(isTelevision: Boolean): Int =
    if (isTelevision) 72 else 56

internal fun tvReportActionFocusBorderWidthDp(isTelevision: Boolean, isFocused: Boolean): Int =
    if (isTelevision && isFocused) 3 else 0

internal fun tvReportActionMinimumHeightDp(isTelevision: Boolean): Int =
    if (isTelevision) 72 else 48

internal fun tvDeviceDetailsTabFocusBorderWidthDp(isTelevision: Boolean, isFocused: Boolean): Int =
    if (isTelevision && isFocused) 3 else 0

internal fun tvDeviceDetailsTabMinimumHeightDp(isTelevision: Boolean): Int =
    if (isTelevision) 72 else 48

internal fun tvBenchmarkActionFocusBorderWidthDp(isTelevision: Boolean, isFocused: Boolean): Int =
    if (isTelevision && isFocused) 3 else 0

internal fun tvBenchmarkActionMinimumHeightDp(isTelevision: Boolean): Int =
    if (isTelevision) 72 else 48

internal fun tvHealthActionFocusBorderWidthDp(isTelevision: Boolean, isFocused: Boolean): Int =
    if (isTelevision && isFocused) 3 else 0

internal fun tvHealthActionMinimumHeightDp(isTelevision: Boolean): Int =
    if (isTelevision) 72 else 48

internal fun tvHealthHistoryActionFocusBorderWidthDp(isTelevision: Boolean, isFocused: Boolean): Int =
    if (isTelevision && isFocused) 3 else 0

internal fun tvHealthHistoryActionMinimumHeightDp(isTelevision: Boolean): Int =
    if (isTelevision) 64 else 48

internal fun tvSensorCardFocusBorderWidthDp(isTelevision: Boolean, isFocused: Boolean): Int =
    if (isTelevision && isFocused) 3 else 0

internal fun tvSensorCardMinimumHeightDp(isTelevision: Boolean): Int =
    if (isTelevision) 96 else 0

internal fun tvSensorActionFocusBorderWidthDp(isTelevision: Boolean, isFocused: Boolean): Int =
    if (isTelevision && isFocused) 3 else 0

internal fun tvSensorActionMinimumHeightDp(isTelevision: Boolean): Int =
    if (isTelevision) 64 else 48

internal fun tvBatteryReadingFocusBorderWidthDp(isTelevision: Boolean, isFocused: Boolean): Int =
    if (isTelevision && isFocused) 3 else 0

internal fun tvBatteryReadingMinimumHeightDp(isTelevision: Boolean): Int =
    if (isTelevision) 80 else 48

internal fun tvBatteryOverviewPaddingDp(isTelevision: Boolean): Int =
    if (isTelevision) 28 else 20

internal fun tvHardwareReadingFocusBorderWidthDp(isTelevision: Boolean, isFocused: Boolean): Int =
    if (isTelevision && isFocused) 3 else 0

internal fun tvHardwareReadingMinimumHeightDp(isTelevision: Boolean): Int =
    if (isTelevision) 80 else 48

internal fun tvHardwareFeaturePanelPaddingDp(isTelevision: Boolean): Int =
    if (isTelevision) 24 else 16


internal fun tvSystemReadingFocusBorderWidthDp(isTelevision: Boolean, isFocused: Boolean): Int =
    if (isTelevision && isFocused) 3 else 0

internal fun tvSystemReadingMinimumHeightDp(isTelevision: Boolean): Int =
    if (isTelevision) 80 else 48

internal fun tvSystemIntelligenceHorizontalPaddingDp(isTelevision: Boolean, widthDp: Int): Int =
    if (isTelevision) tvDisplayHorizontalPaddingDp(widthDp) else 18

internal fun tvSystemIntelligenceTopPaddingDp(isTelevision: Boolean): Int =
    if (isTelevision) 28 else 18

internal fun tvSystemIntelligenceBottomPaddingDp(isTelevision: Boolean): Int =
    if (isTelevision) tvSecondaryPageBottomPaddingDp(true) else 112

internal fun tvSystemIntelligenceItemSpacingDp(isTelevision: Boolean): Int =
    if (isTelevision) 18 else 12


internal fun tvReportHorizontalPaddingDp(isTelevision: Boolean, widthDp: Int): Int =
    if (isTelevision) tvDisplayHorizontalPaddingDp(widthDp) else 18

internal fun tvReportTopPaddingDp(isTelevision: Boolean): Int =
    if (isTelevision) 28 else 18

internal fun tvReportItemSpacingDp(isTelevision: Boolean): Int =
    if (isTelevision) 18 else 12

internal fun tvReportHeaderPaddingDp(isTelevision: Boolean): Int =
    if (isTelevision) 28 else 20
