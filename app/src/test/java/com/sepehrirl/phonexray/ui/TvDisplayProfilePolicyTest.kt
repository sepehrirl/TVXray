package com.sepehrirl.phonexray.ui

import org.junit.Assert.assertEquals
import org.junit.Test

class TvDisplayProfilePolicyTest {
    @Test
    fun classifiesAvailableTvWidthsFor720pAnd1080pLayouts() {
        assertEquals(TvDisplayProfile.COMPACT, tvDisplayProfileForWidthDp(720))
        assertEquals(TvDisplayProfile.HD, tvDisplayProfileForWidthDp(960))
        assertEquals(TvDisplayProfile.FULL_HD, tvDisplayProfileForWidthDp(1280))
    }

    @Test
    fun usesProgressiveHorizontalSpacingForLargerTvLayouts() {
        assertEquals(20, tvDisplayHorizontalPaddingDp(720))
        assertEquals(32, tvDisplayHorizontalPaddingDp(960))
        assertEquals(48, tvDisplayHorizontalPaddingDp(1280))
    }

    @Test
    fun tvSettingsAvoidPhoneBottomNavigationReservedSpace() {
        assertEquals(32, tvSettingsBottomPaddingDp(true))
        assertEquals(112, tvSettingsBottomPaddingDp(false))
    }
}
