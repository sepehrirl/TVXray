package com.sepehrirl.phonexray.ui

import org.junit.Assert.assertEquals
import org.junit.Test

class TvSecondaryPagePolicyTest {
    @Test
    fun focusedSecondaryActionsUseVisibleOutlineOnlyOnTv() {
        assertEquals(0, tvSecondaryActionFocusBorderWidthDp(false, true))
        assertEquals(0, tvSecondaryActionFocusBorderWidthDp(true, false))
        assertEquals(3, tvSecondaryActionFocusBorderWidthDp(true, true))
    }

    @Test
    fun secondaryActionsHaveLargerTouchAndRemoteTargetsOnTv() {
        assertEquals(56, tvSecondaryActionMinimumHeightDp(false))
        assertEquals(72, tvSecondaryActionMinimumHeightDp(true))
    }

    @Test
    fun navigationMenuItemsShowFocusAndUseRemoteSizedTargetsOnlyOnTv() {
        assertEquals(0, tvNavigationMenuItemFocusBorderWidthDp(false, true))
        assertEquals(0, tvNavigationMenuItemFocusBorderWidthDp(true, false))
        assertEquals(3, tvNavigationMenuItemFocusBorderWidthDp(true, true))
        assertEquals(56, tvNavigationMenuItemMinimumHeightDp(false))
        assertEquals(72, tvNavigationMenuItemMinimumHeightDp(true))
    }
    @Test
    fun reportActionFocusIsVisibleAndTargetsAreRemoteSizedOnlyOnTv() {
        assertEquals(0, tvReportActionFocusBorderWidthDp(false, true))
        assertEquals(0, tvReportActionFocusBorderWidthDp(true, false))
        assertEquals(3, tvReportActionFocusBorderWidthDp(true, true))
        assertEquals(48, tvReportActionMinimumHeightDp(false))
        assertEquals(72, tvReportActionMinimumHeightDp(true))
    }
    @Test
    fun deviceDetailsTabsHaveVisibleTvFocusAndRemoteSizedTargets() {
        assertEquals(0, tvDeviceDetailsTabFocusBorderWidthDp(false, true))
        assertEquals(0, tvDeviceDetailsTabFocusBorderWidthDp(true, false))
        assertEquals(3, tvDeviceDetailsTabFocusBorderWidthDp(true, true))
        assertEquals(48, tvDeviceDetailsTabMinimumHeightDp(false))
        assertEquals(72, tvDeviceDetailsTabMinimumHeightDp(true))
    }

    @Test
    fun storageBenchmarkActionHasVisibleTvFocusAndRemoteSizedTarget() {
        assertEquals(0, tvBenchmarkActionFocusBorderWidthDp(false, true))
        assertEquals(0, tvBenchmarkActionFocusBorderWidthDp(true, false))
        assertEquals(3, tvBenchmarkActionFocusBorderWidthDp(true, true))
        assertEquals(48, tvBenchmarkActionMinimumHeightDp(false))
        assertEquals(72, tvBenchmarkActionMinimumHeightDp(true))
    }
    @Test
    fun deviceHealthActionsShowTvFocusAndUseRemoteSizedTargets() {
        assertEquals(0, tvHealthActionFocusBorderWidthDp(false, true))
        assertEquals(0, tvHealthActionFocusBorderWidthDp(true, false))
        assertEquals(3, tvHealthActionFocusBorderWidthDp(true, true))
        assertEquals(48, tvHealthActionMinimumHeightDp(false))
        assertEquals(72, tvHealthActionMinimumHeightDp(true))
    }

    @Test
    fun deviceHealthHistoryActionsUseRemoteSizedTargets() {
        assertEquals(0, tvHealthHistoryActionFocusBorderWidthDp(false, true))
        assertEquals(0, tvHealthHistoryActionFocusBorderWidthDp(true, false))
        assertEquals(3, tvHealthHistoryActionFocusBorderWidthDp(true, true))
        assertEquals(48, tvHealthHistoryActionMinimumHeightDp(false))
        assertEquals(64, tvHealthHistoryActionMinimumHeightDp(true))
    }
    @Test
    fun sensorCardsShowTvFocusAndUseRemoteSizedTargets() {
        assertEquals(0, tvSensorCardFocusBorderWidthDp(false, true))
        assertEquals(0, tvSensorCardFocusBorderWidthDp(true, false))
        assertEquals(3, tvSensorCardFocusBorderWidthDp(true, true))
        assertEquals(0, tvSensorCardMinimumHeightDp(false))
        assertEquals(96, tvSensorCardMinimumHeightDp(true))
    }

    @Test
    fun sensorLabActionsUseRemoteSizedTargets() {
        assertEquals(0, tvSensorActionFocusBorderWidthDp(false, true))
        assertEquals(0, tvSensorActionFocusBorderWidthDp(true, false))
        assertEquals(3, tvSensorActionFocusBorderWidthDp(true, true))
        assertEquals(48, tvSensorActionMinimumHeightDp(false))
        assertEquals(64, tvSensorActionMinimumHeightDp(true))
    }
    @Test
    fun batteryReadingsShowTvFocusAndUseRemoteSizedTargets() {
        assertEquals(0, tvBatteryReadingFocusBorderWidthDp(false, true))
        assertEquals(0, tvBatteryReadingFocusBorderWidthDp(true, false))
        assertEquals(3, tvBatteryReadingFocusBorderWidthDp(true, true))
        assertEquals(48, tvBatteryReadingMinimumHeightDp(false))
        assertEquals(80, tvBatteryReadingMinimumHeightDp(true))
    }

    @Test
    fun batteryOverviewUsesTvComfortablePaddingWithoutChangingPhoneLayout() {
        assertEquals(20, tvBatteryOverviewPaddingDp(false))
        assertEquals(28, tvBatteryOverviewPaddingDp(true))
    }
    @Test
    fun hardwareReadingsShowTvFocusAndUseRemoteSizedTargets() {
        assertEquals(0, tvHardwareReadingFocusBorderWidthDp(false, true))
        assertEquals(0, tvHardwareReadingFocusBorderWidthDp(true, false))
        assertEquals(3, tvHardwareReadingFocusBorderWidthDp(true, true))
        assertEquals(48, tvHardwareReadingMinimumHeightDp(false))
        assertEquals(80, tvHardwareReadingMinimumHeightDp(true))
    }

    @Test
    fun hardwareFeaturePanelUsesTvSpacingWithoutChangingPhoneLayout() {
        assertEquals(16, tvHardwareFeaturePanelPaddingDp(false))
        assertEquals(24, tvHardwareFeaturePanelPaddingDp(true))
    }

    @Test
    fun systemReadingsShowVisibleRemoteFocusAndReadableTargets() {
        assertEquals(0, tvSystemReadingFocusBorderWidthDp(false, true))
        assertEquals(0, tvSystemReadingFocusBorderWidthDp(true, false))
        assertEquals(3, tvSystemReadingFocusBorderWidthDp(true, true))
        assertEquals(48, tvSystemReadingMinimumHeightDp(false))
        assertEquals(80, tvSystemReadingMinimumHeightDp(true))
    }

    @Test
    fun systemIntelligenceUsesTvSpacingWithoutChangingPhoneLayout() {
        assertEquals(18, tvSystemIntelligenceHorizontalPaddingDp(false, 1280))
        assertEquals(20, tvSystemIntelligenceHorizontalPaddingDp(true, 720))
        assertEquals(32, tvSystemIntelligenceHorizontalPaddingDp(true, 960))
        assertEquals(48, tvSystemIntelligenceHorizontalPaddingDp(true, 1280))
        assertEquals(18, tvSystemIntelligenceTopPaddingDp(false))
        assertEquals(28, tvSystemIntelligenceTopPaddingDp(true))
        assertEquals(112, tvSystemIntelligenceBottomPaddingDp(false))
        assertEquals(32, tvSystemIntelligenceBottomPaddingDp(true))
        assertEquals(12, tvSystemIntelligenceItemSpacingDp(false))
        assertEquals(18, tvSystemIntelligenceItemSpacingDp(true))
    }

    @Test
    fun reportPageUsesTvSafeAreaAndReadableSpacing() {
        assertEquals(18, tvReportHorizontalPaddingDp(false, 1280))
        assertEquals(20, tvReportHorizontalPaddingDp(true, 720))
        assertEquals(32, tvReportHorizontalPaddingDp(true, 960))
        assertEquals(48, tvReportHorizontalPaddingDp(true, 1280))
        assertEquals(18, tvReportTopPaddingDp(false))
        assertEquals(28, tvReportTopPaddingDp(true))
        assertEquals(12, tvReportItemSpacingDp(false))
        assertEquals(18, tvReportItemSpacingDp(true))
        assertEquals(20, tvReportHeaderPaddingDp(false))
        assertEquals(28, tvReportHeaderPaddingDp(true))
    }
}
