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
    @Test
    fun displayDetailCardsShowRemoteFocusAndUseReadableTargets() {
        assertEquals(0, tvDisplayDetailFocusBorderWidthDp(false, true))
        assertEquals(0, tvDisplayDetailFocusBorderWidthDp(true, false))
        assertEquals(3, tvDisplayDetailFocusBorderWidthDp(true, true))
        assertEquals(48, tvDisplayDetailMinimumHeightDp(false))
        assertEquals(72, tvDisplayDetailMinimumHeightDp(true))
    }

    @Test
    fun displayHeroUsesTvSizedSpacingWithoutChangingPhoneSpacing() {
        assertEquals(20, tvDisplayHeroPaddingDp(false))
        assertEquals(28, tvDisplayHeroPaddingDp(true))
    }
}
