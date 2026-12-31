package com.arteva.folkarts.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density

@Immutable
data class ArtevaExtendedColors(
    val gold: Color,
    val onGold: Color,
    val goldContainer: Color,
    val heroStart: Color,
    val heroEnd: Color,
    val divider: Color,
    val chipUnselected: Color
)

private val LightExtendedColors = ArtevaExtendedColors(
    gold = AntiqueGold,
    onGold = EspressoBrown,
    goldContainer = GoldSoft,
    heroStart = TerracottaPrimary,
    heroEnd = Color(0xFF6B2D18),
    divider = CreamWarmOutline,
    chipUnselected = CreamParchment
)

private val DarkExtendedColors = ArtevaExtendedColors(
    gold = GoldNight,
    onGold = NightCanvas,
    goldContainer = Color(0xFF4A3511),
    heroStart = Color(0xFF8F3822),
    heroEnd = Color(0xFF3E1E12),
    divider = NightOutline,
    chipUnselected = NightSurfaceVariant
)

val LocalArtevaColors = staticCompositionLocalOf { LightExtendedColors }

private val LightColorScheme = lightColorScheme(
    primary = TerracottaPrimary,
    onPrimary = CreamSurface,
    primaryContainer = TerracottaSoft,
    onPrimaryContainer = Color(0xFF431105),
    secondary = UmberSecondary,
    onSecondary = CreamSurface,
    secondaryContainer = UmberContainer,
    onSecondaryContainer = EspressoBrown,
    tertiary = AntiqueGold,
    onTertiary = EspressoBrown,
    tertiaryContainer = GoldSoft,
    onTertiaryContainer = Color(0xFF3A2600),
    background = CreamCanvas,
    onBackground = EspressoBrown,
    surface = CreamSurface,
    onSurface = EspressoBrown,
    surfaceVariant = CreamParchment,
    onSurfaceVariant = WalnutBrown,
    outline = CreamWarmOutline,
    error = ClayError,
    onError = Color.White
)

private val DarkColorScheme = darkColorScheme(
    primary = TerracottaNight,
    onPrimary = Color(0xFF561806),
    primaryContainer = TerracottaDeep,
    onPrimaryContainer = TerracottaSoft,
    secondary = UmberNight,
    onSecondary = Color(0xFF3D220E),
    secondaryContainer = Color(0xFF553219),
    onSecondaryContainer = UmberContainer,
    tertiary = GoldNight,
    onTertiary = Color(0xFF3D2800),
    tertiaryContainer = Color(0xFF573B06),
    onTertiaryContainer = GoldShimmer,
    background = NightCanvas,
    onBackground = NightCreamInk,
    surface = NightSurface,
    onSurface = NightCreamInk,
    surfaceVariant = NightSurfaceVariant,
    onSurfaceVariant = NightMutedSand,
    outline = NightOutline,
    error = ClayErrorLight,
    onError = Color(0xFF690005)
)

object ArtevaThemeTokens {
    val extendedColors: ArtevaExtendedColors
        @Composable get() = LocalArtevaColors.current
}

@Composable
fun ArtevaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    fontScale: Float = 1.0f,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors
    val currentDensity = LocalDensity.current

    CompositionLocalProvider(
        LocalArtevaColors provides extendedColors,
        LocalDensity provides Density(
            density = currentDensity.density,
            fontScale = currentDensity.fontScale * fontScale
        )
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = ArtevaTypography,
            shapes = ArtevaShapes,
            content = content
        )
    }
}
