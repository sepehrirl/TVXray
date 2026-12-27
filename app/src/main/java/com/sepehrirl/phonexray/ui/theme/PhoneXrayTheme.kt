package com.sepehrirl.phonexray.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.sepehrirl.phonexray.R
import com.sepehrirl.phonexray.domain.AppThemeMode

/**
 * Estedad variable font, bundled locally so Persian typography works offline.
 * Repeated weight entries let Compose select the matching variable-font weight.
 */
private val EstedadFontFamily = FontFamily(
    Font(R.font.estedad_variable, weight = FontWeight.Thin),
    Font(R.font.estedad_variable, weight = FontWeight.ExtraLight),
    Font(R.font.estedad_variable, weight = FontWeight.Light),
    Font(R.font.estedad_variable, weight = FontWeight.Normal),
    Font(R.font.estedad_variable, weight = FontWeight.Medium),
    Font(R.font.estedad_variable, weight = FontWeight.SemiBold),
    Font(R.font.estedad_variable, weight = FontWeight.Bold),
    Font(R.font.estedad_variable, weight = FontWeight.ExtraBold),
    Font(R.font.estedad_variable, weight = FontWeight.Black)
)

private val XrayTypography = Typography().let { base ->
    base.copy(
        displayLarge = base.displayLarge.copy(fontFamily = EstedadFontFamily),
        displayMedium = base.displayMedium.copy(fontFamily = EstedadFontFamily),
        displaySmall = base.displaySmall.copy(fontFamily = EstedadFontFamily),
        headlineLarge = base.headlineLarge.copy(fontFamily = EstedadFontFamily),
        headlineMedium = base.headlineMedium.copy(fontFamily = EstedadFontFamily),
        headlineSmall = base.headlineSmall.copy(fontFamily = EstedadFontFamily),
        titleLarge = base.titleLarge.copy(fontFamily = EstedadFontFamily),
        titleMedium = base.titleMedium.copy(fontFamily = EstedadFontFamily),
        titleSmall = base.titleSmall.copy(fontFamily = EstedadFontFamily),
        bodyLarge = base.bodyLarge.copy(fontFamily = EstedadFontFamily),
        bodyMedium = base.bodyMedium.copy(fontFamily = EstedadFontFamily),
        bodySmall = base.bodySmall.copy(fontFamily = EstedadFontFamily),
        labelLarge = base.labelLarge.copy(fontFamily = EstedadFontFamily),
        labelMedium = base.labelMedium.copy(fontFamily = EstedadFontFamily),
        labelSmall = base.labelSmall.copy(fontFamily = EstedadFontFamily)
    )
}

private val XrayDarkColors = darkColorScheme(
    primary = Color(0xFF42B7FF),
    onPrimary = Color(0xFF001D35),
    primaryContainer = Color(0xFF063B72),
    onPrimaryContainer = Color(0xFFD6EDFF),
    secondary = Color(0xFF79D0FF),
    onSecondary = Color(0xFF002B42),
    tertiary = Color(0xFF8EA7FF),
    onTertiary = Color(0xFF071B45),
    background = Color(0xFF050D1D),
    surface = Color(0xFF0A1830),
    surfaceVariant = Color(0xFF10284A),
    onBackground = Color(0xFFEAF6FF),
    onSurface = Color(0xFFEAF6FF),
    onSurfaceVariant = Color(0xFFA9C3DF),
    outline = Color(0xFF6D8FB3),
    outlineVariant = Color(0xFF294466),
    error = Color(0xFFFF8A80)
)

private val XrayLightColors = lightColorScheme(
    primary = Color(0xFF075AA8),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD7EBFF),
    onPrimaryContainer = Color(0xFF082B4A),
    secondary = Color(0xFF356D9D),
    tertiary = Color(0xFF526DA8),
    background = Color(0xFFF2F7FC),
    surface = Color(0xFFFFFFFF),
    surfaceVariant = Color(0xFFE4EFFA),
    onBackground = Color(0xFF112B46),
    onSurface = Color(0xFF112B46),
    onSurfaceVariant = Color(0xFF425F7C),
    outline = Color(0xFF607D9B),
    outlineVariant = Color(0xFFC6D8EA),
    error = Color(0xFFBA1A1A)
)

@Composable
fun PhoneXrayTheme(themeMode: AppThemeMode = AppThemeMode.DARK, content: @Composable () -> Unit) {
    val dark = when (themeMode) {
        AppThemeMode.DARK -> true
        AppThemeMode.LIGHT -> false
        AppThemeMode.SYSTEM -> isSystemInDarkTheme()
    }
    MaterialTheme(
        colorScheme = if (dark) XrayDarkColors else XrayLightColors,
        typography = XrayTypography,
        content = content
    )
}
