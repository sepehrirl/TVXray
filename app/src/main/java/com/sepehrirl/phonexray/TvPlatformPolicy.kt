package com.sepehrirl.phonexray

internal object TvPlatformPolicy {
    fun shouldUseTvUi(
        hasLeanbackFeature: Boolean,
        isTelevisionUiMode: Boolean
    ): Boolean = hasLeanbackFeature || isTelevisionUiMode
}
