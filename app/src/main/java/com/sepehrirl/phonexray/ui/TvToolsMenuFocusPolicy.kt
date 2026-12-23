package com.sepehrirl.phonexray.ui

internal fun tvToolsMenuShouldRequestInitialFocus(
    isTelevision: Boolean,
    visible: Boolean
): Boolean = isTelevision && visible
