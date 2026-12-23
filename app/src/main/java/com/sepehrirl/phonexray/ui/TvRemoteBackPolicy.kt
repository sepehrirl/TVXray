package com.sepehrirl.phonexray.ui

internal enum class TvBackAction {
    DISMISS_OVERLAY,
    COLLAPSE_TOOLS,
    NAVIGATE_HOME,
    NO_OP
}

/**
 * Resolves the expected Back-key behavior for the TV navigation shell.
 * Phone navigation is deliberately left to the existing platform behavior.
 */
internal fun tvBackAction(
    isTelevision: Boolean,
    overlayVisible: Boolean,
    toolsExpanded: Boolean,
    selectedTab: Int
): TvBackAction {
    if (!isTelevision) return TvBackAction.NO_OP
    if (overlayVisible) return TvBackAction.DISMISS_OVERLAY
    if (toolsExpanded) return TvBackAction.COLLAPSE_TOOLS
    if (selectedTab != 0) return TvBackAction.NAVIGATE_HOME
    return TvBackAction.NO_OP
}
