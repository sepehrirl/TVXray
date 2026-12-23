package com.sepehrirl.phonexray.ui

internal fun tvToolsMenuShouldRequestInitialFocus(
    isTelevision: Boolean,
    visible: Boolean,
    contentComposed: Boolean
): Boolean = isTelevision && visible && contentComposed
