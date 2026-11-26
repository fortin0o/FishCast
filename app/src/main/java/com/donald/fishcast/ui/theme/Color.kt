package com.donald.fishcast.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Bank Executive Navy & Oceanic Palette
val BankNavyDeep = Color(0xFF001F3F)
val BankNavyDark = Color(0xFF002B54)
val BankNavyPrimary = Color(0xFF003B73)
val BankNavyMedium = Color(0xFF004E98)
val ElectricBlue = Color(0xFF0066FF)
val ElectricBlueLight = Color(0xFFE8F1FF)
val CyanAccent = Color(0xFF0284C7)
val CyanAccentLight = Color(0xFFE0F7FC)

// Refined Ergonomic Dark Mode Palette (Natural Marine & Clean Charcoal)
val OceanicBlueDark = Color(0xFF4C8DF5)
val OceanicBlueDarkContainer = Color(0xFF1A263B)
val MarineTealDark = Color(0xFF38BDF8)
val MarineTealDarkContainer = Color(0xFF162633)

// Luxury Accents
val LuxuryGold = Color(0xFFE5A93C)
val LuxuryGoldLight = Color(0xFFFFF6E5)
val GoldGradientStart = Color(0xFFFFD56B)
val GoldGradientEnd = Color(0xFFD4901B)

val ScoreExcellent = Color(0xFF00B074)
val ScoreExcellentBg = Color(0xFFE6F8F1)
val ScoreGood = Color(0xFF007DFE)
val ScoreGoodBg = Color(0xFFEAF4FE)
val ScorePoor = Color(0xFFEF4444)
val ScorePoorBg = Color(0xFFFEECEB)
val ScorePoorBgDark = Color(0xFF381A1A)

// Neutral Foundation - Light Mode (Clean executive canvas)
val LightBackground = Color(0xFFF3F6FA)
val LightSurface = Color(0xFFFFFFFF)
val LightSurfaceSubtle = Color(0xFFF8FAFC)
val LightBorder = Color(0xFFE2E8F0)
val LightBorderSubtle = Color(0xFFEDF2F7)
val LightOnSurface = Color(0xFF0F1B2D)
val LightOnSurfaceVariant = Color(0xFF5B6B82)
val LightOnSurfaceMuted = Color(0xFF8E9EB5)

// Neutral Foundation - Dark Mode (Refined Slate Charcoal, NO neon tints)
val DarkBackground = Color(0xFF0F1318)
val DarkSurface = Color(0xFF171C24)
val DarkSurfaceSubtle = Color(0xFF1F2633)
val DarkBorder = Color(0xFF293142)
val DarkBorderSubtle = Color(0xFF1E2430)
val DarkOnSurface = Color(0xFFF1F5F9)
val DarkOnSurfaceVariant = Color(0xFF94A3B8)
val DarkOnSurfaceMuted = Color(0xFF64748B)

// Glassmorphism & Depth Layers
val GlassCardLight = Color(0xF5FFFFFF)
val GlassCardDark = Color(0xF2171C24)
val GlassBorderLight = Color(0x330066FF)
val GlassBorderDark = Color(0x24FFFFFF)

// Hero Gradients
val CardGradientNavy = Brush.linearGradient(
    colors = listOf(
        Color(0xFF041E42),
        Color(0xFF003865),
        Color(0xFF005696)
    )
)

val HeroHeaderGradientLight = Brush.verticalGradient(
    colors = listOf(
        Color(0xFF002952),
        Color(0xFF004382),
        Color(0xFF005BA6)
    )
)

val HeroHeaderGradientDark = Brush.verticalGradient(
    colors = listOf(
        Color(0xFF131924),
        Color(0xFF18202E),
        Color(0xFF1D2637)
    )
)
