package com.sepehrirl.phonexray.ui

import org.junit.Assert.assertEquals
import org.junit.Test

class TvSecondaryPageLayoutPolicyTest {
    @Test
    fun secondaryPagesUseCompactBottomInsetOnTelevision() {
        assertEquals(32, tvSecondaryPageBottomPaddingDp(isTelevision = true))
    }

    @Test
    fun secondaryPagesKeepPhoneNavigationInsetOnMobile() {
        assertEquals(112, tvSecondaryPageBottomPaddingDp(isTelevision = false))
    }
}
