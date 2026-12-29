package com.sepehrirl.phonexray.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusGroup
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.focusRestorer
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.border
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

internal fun tvNavigationDestinationForTab(tab: Int): Int = when (tab) {
    0 -> 0
    10 -> 10
    11 -> 11
    in 1..9 -> 4
    else -> 0
}

internal fun tvNavigationFocusTargetForTab(
    tab: Int,
    toolsCollapsedWithoutNavigation: Boolean = false
): Int = if (toolsCollapsedWithoutNavigation) 4 else tvNavigationDestinationForTab(tab)

@OptIn(ExperimentalComposeUiApi::class)
@Composable
internal fun TvNavigationRail(
    selectedTab: Int,
    isPersian: Boolean,
    onNavigate: (Int) -> Unit,
    onToggleTools: () -> Unit,
    toolsExpanded: Boolean,
    toolsMenuFocusRequester: FocusRequester? = null,
    railWidthDp: Int = 156,
    modifier: Modifier = Modifier
) {
    // Restore the last focused rail item when focus returns from page content.
    // Home is used only as the initial fallback before any rail item has been focused.
    val homeFocusRequester = remember { FocusRequester() }
    val aiFocusRequester = remember { FocusRequester() }
    val healthFocusRequester = remember { FocusRequester() }
    val toolsFocusRequester = toolsMenuFocusRequester ?: remember { FocusRequester() }
    val selectedFocusRequester = when (tvNavigationFocusTargetForTab(selectedTab)) {
        10 -> aiFocusRequester
        11 -> healthFocusRequester
        4 -> toolsFocusRequester
        else -> homeFocusRequester
    }
    var previousSelectedTab by remember { mutableStateOf(selectedTab) }
    var previousToolsExpanded by remember { mutableStateOf(false) }

    LaunchedEffect(selectedTab, toolsExpanded) {
        if (!toolsExpanded) {
            val dismissedToolsWithoutNavigation =
                previousToolsExpanded && previousSelectedTab == selectedTab
            val focusTarget = tvNavigationFocusTargetForTab(
                selectedTab,
                toolsCollapsedWithoutNavigation = dismissedToolsWithoutNavigation
            )
            val requester = when (focusTarget) {
                10 -> aiFocusRequester
                11 -> healthFocusRequester
                4 -> toolsFocusRequester
                else -> homeFocusRequester
            }
            requester.requestFocus()
        }
        previousSelectedTab = selectedTab
        previousToolsExpanded = toolsExpanded
    }

    Surface(
        modifier = modifier.width(railWidthDp.dp),
        shape = RoundedCornerShape(26.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f),
        tonalElevation = 5.dp,
        shadowElevation = 12.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 18.dp)
                .focusRestorer { homeFocusRequester }
                .focusGroup(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "TVXray",
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 18.sp,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            TvNavigationItem(
                icon = Icons.Default.Home,
                label = if (isPersian) "خانه" else "Home",
                selected = tvNavigationDestinationForTab(selectedTab) == 0,
                onClick = { onNavigate(0) },
                focusRequester = homeFocusRequester
            )
            TvNavigationItem(
                icon = Icons.Default.AutoAwesome,
                label = if (isPersian) "هوش مصنوعی" else "AI assistant",
                selected = tvNavigationDestinationForTab(selectedTab) == 10,
                onClick = { onNavigate(10) },
                focusRequester = aiFocusRequester
            )
            TvNavigationItem(
                icon = Icons.Default.Favorite,
                label = if (isPersian) "سلامت" else "Device health",
                selected = tvNavigationDestinationForTab(selectedTab) == 11,
                onClick = { onNavigate(11) },
                focusRequester = healthFocusRequester
            )
            TvNavigationItem(
                icon = Icons.Default.MoreHoriz,
                label = if (isPersian) "ابزارها" else "Tools",
                selected = tvNavigationDestinationForTab(selectedTab) == 4 || toolsExpanded,
                onClick = onToggleTools,
                focusRequester = toolsFocusRequester
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = if (isPersian) "با کلیدهای جهت‌دار حرکت کن" else "Navigate with your remote",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 10.sp,
                lineHeight = 14.sp
            )
        }
    }
}

@Composable
private fun TvNavigationItem(
    icon: ImageVector,
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    focusRequester: FocusRequester? = null
) {
    var focused by remember { mutableStateOf(false) }
    val shape = RoundedCornerShape(17.dp)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .then(if (focusRequester != null) Modifier.focusRequester(focusRequester) else Modifier)
            .onFocusChanged { focused = it.isFocused }
            .clip(shape)
            .background(
                if (selected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.9f)
                else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.52f),
                shape
            )
            .then(
                if (focused) Modifier.border(2.dp, MaterialTheme.colorScheme.primary, shape)
                else Modifier
            )
            .clickable(onClick = onClick)
            .heightIn(min = 58.dp)
            .padding(horizontal = 11.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = if (selected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = label,
            color = if (selected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface,
            fontSize = 12.sp,
            fontWeight = if (selected || focused) FontWeight.Bold else FontWeight.Medium,
            maxLines = 2
        )
    }
}
