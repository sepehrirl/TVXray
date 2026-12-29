package com.sepehrirl.phonexray.ui

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class TvDeviceDetailsFocusPolicyTest {
    @Test
    fun initialFocusUsesTheCurrentlySelectedSection() {
        assertEquals(0, tvDeviceDetailsInitialFocusIndex(selectedSection = 0, sectionCount = 3))
        assertEquals(1, tvDeviceDetailsInitialFocusIndex(selectedSection = 1, sectionCount = 3))
        assertEquals(2, tvDeviceDetailsInitialFocusIndex(selectedSection = 2, sectionCount = 3))
    }

    @Test
    fun initialFocusClampsAnOutOfRangeSelectionToAvailableSections() {
        assertEquals(0, tvDeviceDetailsInitialFocusIndex(selectedSection = -1, sectionCount = 3))
        assertEquals(2, tvDeviceDetailsInitialFocusIndex(selectedSection = 5, sectionCount = 3))
    }

    @Test
    fun initialFocusIsAbsentWhenThereAreNoSections() {
        assertNull(tvDeviceDetailsInitialFocusIndex(selectedSection = 0, sectionCount = 0))
    }
}
