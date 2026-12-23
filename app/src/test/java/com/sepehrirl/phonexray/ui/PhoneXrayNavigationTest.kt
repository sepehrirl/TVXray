package com.sepehrirl.phonexray.ui

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import androidx.compose.ui.unit.LayoutDirection
import org.junit.Test

class PhoneXrayNavigationTest {
    @Test
    fun toolsMenuRemainsSelectedForGroupedDestinations() {
        listOf(1, 2, 3, 4, 5, 6, 7, 8, 9).forEach { destination ->
            assertTrue(isFloatingNavigationItemSelected(destination, 4))
        }
    }

    @Test
    fun primaryDestinationsAreSelectedIndependently() {
        listOf(0, 10, 11).forEach { destination ->
            assertTrue(isFloatingNavigationItemSelected(destination, destination))
            listOf(0, 10, 11).filter { it != destination }.forEach { other ->
                assertFalse(isFloatingNavigationItemSelected(destination, other))
            }
        }
    }

    @Test
    fun compactNavigationUsesFourSlots() {
        assertTrue(floatingNavigationIndexForTab(0) == 0)
        assertTrue(floatingNavigationIndexForTab(10) == 1)
        assertTrue(floatingNavigationIndexForTab(11) == 2)
        listOf(1, 2, 3, 4, 5, 6, 7, 8, 9).forEach { destination ->
            assertTrue(floatingNavigationIndexForTab(destination) == 3)
        }
        assertEquals(3, floatingNavigationIndexForTab(8))
    }

    @Test
    fun moreToolsShowsOnlyDistinctUsefulDestinations() {
        assertEquals(listOf(5, 6, 8), moreToolsEntries(true).map { it.destination })
        assertEquals(listOf(5, 6, 8), moreToolsEntries(false).map { it.destination })
        assertFalse(moreToolsEntries(true).any { it.destination == 10 })
    }

    @Test
    fun settingsIsPartOfToolsNavigationAndReturnsToToolsCenter() {
        assertTrue(isFloatingNavigationItemSelected(8, 4))
        assertEquals(3, floatingNavigationIndexForTab(8))
        assertEquals(4, floatingNavigationBackTarget(8))
    }

    @Test
    fun aiScreenReturnsToTheDestinationThatOpenedIt() {
        assertEquals(11, aiReturnTarget(11))
        assertEquals(8, aiReturnTarget(8))
        assertEquals(0, aiReturnTarget(10))
    }

    @Test
    fun floatingIndicatorMovesInTheCorrectDirectionForRtlAndLtr() {
        assertTrue(floatingNavigationIndicatorDirection(LayoutDirection.Ltr) == 1)
        assertTrue(floatingNavigationIndicatorDirection(LayoutDirection.Rtl) == -1)
    }

    @Test
    fun toolsMenuIsNotSelectedForPrimaryDestinations() {
        listOf(0, 10, 11).forEach { destination ->
            assertFalse(isFloatingNavigationItemSelected(destination, 4))
        }
    }

    @Test
    fun tvNavigationMapsEveryScreenToItsPrimaryDestination() {
        assertEquals(0, tvNavigationDestinationForTab(0))
        assertEquals(10, tvNavigationDestinationForTab(10))
        assertEquals(11, tvNavigationDestinationForTab(11))
        listOf(1, 2, 3, 4, 5, 6, 7, 8, 9).forEach { tab ->
            assertEquals(4, tvNavigationDestinationForTab(tab))
        }
    }
    @Test
    fun tvNavigationFocusReturnsToTheSelectedPrimaryDestination() {
        assertEquals(0, tvNavigationFocusTargetForTab(0))
        assertEquals(10, tvNavigationFocusTargetForTab(10))
        assertEquals(11, tvNavigationFocusTargetForTab(11))
        listOf(1, 2, 3, 4, 5, 6, 7, 8, 9).forEach { tab ->
            assertEquals(4, tvNavigationFocusTargetForTab(tab))
        }
        assertEquals(4, tvNavigationFocusTargetForTab(0, toolsCollapsedWithoutNavigation = true))
        assertEquals(4, tvNavigationFocusTargetForTab(10, toolsCollapsedWithoutNavigation = true))
    }

}
