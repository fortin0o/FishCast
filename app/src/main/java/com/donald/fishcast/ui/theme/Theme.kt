package com.donald.fishcast.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

val LocalIsDarkTheme = staticCompositionLocalOf { false }

private val DarkColorScheme = darkColorScheme(
    primary = OceanicBlueDark,
    onPrimary = Color.White,
    primaryContainer = OceanicBlueDarkContainer,
    onPrimaryContainer = Color(0xFFD6E4FF),
    secondary = MarineTealDark,
    onSecondary = Color(0xFF0B1B26),
    secondaryContainer = MarineTealDarkContainer,
    onSecondaryContainer = Color(0xFFC7EDFA),
    tertiary = LuxuryGold,
    onTertiary = Color.Black,
    background = DarkBackground,
    onBackground = DarkOnSurface,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceSubtle,
    onSurfaceVariant = DarkOnSurfaceVariant,
    outline = DarkBorder,
    outlineVariant = DarkBorderSubtle,
    error = ScorePoor,
    onError = Color.White,
    errorContainer = ScorePoorBgDark
)

private val LightColorScheme = lightColorScheme(
    primary = BankNavyPrimary,
    onPrimary = Color.White,
    primaryContainer = ElectricBlueLight,
    onPrimaryContainer = BankNavyDeep,
    secondary = ElectricBlue,
    onSecondary = Color.White,
    secondaryContainer = CyanAccentLight,
    onSecondaryContainer = BankNavyPrimary,
    tertiary = LuxuryGold,
    onTertiary = Color.White,
    background = LightBackground,
    onBackground = LightOnSurface,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceSubtle,
    onSurfaceVariant = LightOnSurfaceVariant,
    outline = LightBorder,
    outlineVariant = LightBorderSubtle,
    error = ScorePoor,
    onError = Color.White,
    errorContainer = ScorePoorBg
)

@Composable
fun FishCastTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    CompositionLocalProvider(LocalIsDarkTheme provides darkTheme) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}
