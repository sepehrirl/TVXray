package com.sepehrirl.phonexray

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TvPlatformPolicyTest {
    @Test
    fun leanbackFeatureEnablesTvExperience() {
        assertTrue(TvPlatformPolicy.shouldUseTvUi(hasLeanbackFeature = true, isTelevisionUiMode = false))
    }

    @Test
    fun televisionUiModeEnablesTvExperience() {
        assertTrue(TvPlatformPolicy.shouldUseTvUi(hasLeanbackFeature = false, isTelevisionUiMode = true))
    }

    @Test
    fun ordinaryPhoneDoesNotEnableTvExperience() {
        assertFalse(TvPlatformPolicy.shouldUseTvUi(hasLeanbackFeature = false, isTelevisionUiMode = false))
    }
}
