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
    fun navigationMenuItemsShowFocusAndUseRemoteSizedTargetsOnlyOnTv() {
        assertEquals(0, tvNavigationMenuItemFocusBorderWidthDp(false, true))
        assertEquals(0, tvNavigationMenuItemFocusBorderWidthDp(true, false))
        assertEquals(3, tvNavigationMenuItemFocusBorderWidthDp(true, true))
        assertEquals(56, tvNavigationMenuItemMinimumHeightDp(false))
        assertEquals(72, tvNavigationMenuItemMinimumHeightDp(true))
    }
}
