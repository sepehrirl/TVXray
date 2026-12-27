package com.sepehrirl.phonexray.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * Semantic design tokens shared by TVXray screens.
 * Diagnostic states must always have a readable label; never communicate status by color alone.
 */
object PhoneXrayTokens {
    val Accent = Color(0xFF42B7FF)
    val AccentSoft = Color(0xFFD6EDFF)
    val CanvasDark = Color(0xFF050D1D)
    val SurfaceDark = Color(0xFF0A1830)
    val SurfaceRaisedDark = Color(0xFF10284A)
    val TextPrimaryDark = Color(0xFFEAF6FF)
    val TextSecondaryDark = Color(0xFFA9C3DF)
    val TextMutedDark = Color(0xFF6D8FB3)
    val StatusAvailable = Color(0xFF9BEA70)
    val StatusUnavailable = Color(0xFFE7C47A)
    val StatusError = Color(0xFFFF8A80)

    val ScreenHorizontalPadding = 16.dp
    val ScreenVerticalPadding = 16.dp
    val SectionSpacing = 16.dp
    val CardPadding = 16.dp
    val CardCornerRadius = 20.dp
    val HeroCornerRadius = 28.dp
    val CompactCornerRadius = 14.dp
    val MinimumTouchTarget = 48.dp
}
