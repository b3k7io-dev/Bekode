package com.bekode.app.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * Claude + Linear editorial palettes.
 *
 * Dark (primary): warm graphite surfaces (#1A1917 / #22211E / #2A2825) with
 * subtle warm hairline borders (#33312D / #45423D) and muted terracotta accent (#D97757).
 * Light: warm paper (#F7F5F0 / #EFECE6 / #FFFFFF) with deeper terracotta (#C15F3C).
 */
internal val LightColors = lightColorScheme(
    primary = Color(0xFFC15F3C),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFF3E6DF),
    onPrimaryContainer = Color(0xFF1F1E1C),
    secondary = Color(0xFF635E56),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFE9E5DD),
    onSecondaryContainer = Color(0xFF1F1E1C),
    tertiary = Color(0xFF8E887E),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFEFECE6),
    onTertiaryContainer = Color(0xFF1F1E1C),
    error = Color(0xFFB2433E),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFF5DFDD),
    onErrorContainer = Color(0xFF5B1E1B),
    background = Color(0xFFF7F5F0),
    onBackground = Color(0xFF1F1E1C),
    surface = Color(0xFFEFECE6),
    onSurface = Color(0xFF1F1E1C),
    surfaceVariant = Color(0xFFE9E5DD),
    onSurfaceVariant = Color(0xFF635E56),
    outline = Color(0xFFC9C2B6),
    outlineVariant = Color(0xFFE2DDD4),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFEFECE6),
    surfaceContainer = Color(0xFFE9E5DD),
    surfaceContainerHigh = Color(0xFFE2DDD4),
    surfaceContainerHighest = Color(0xFFD8D2C8),
    inverseSurface = Color(0xFF22211E),
    inverseOnSurface = Color(0xFFEDEBE6),
    inversePrimary = Color(0xFFD97757),
    scrim = Color(0xFF000000),
)

internal val DarkColors = darkColorScheme(
    primary = Color(0xFFD97757),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFF2F231E),
    onPrimaryContainer = Color(0xFFEDEBE6),
    secondary = Color(0xFFA8A29A),
    onSecondary = Color(0xFF1A1917),
    secondaryContainer = Color(0xFF2A2825),
    onSecondaryContainer = Color(0xFFEDEBE6),
    tertiary = Color(0xFF78736C),
    onTertiary = Color(0xFF1A1917),
    tertiaryContainer = Color(0xFF22211E),
    onTertiaryContainer = Color(0xFFEDEBE6),
    error = Color(0xFFC95F5A),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFF3A201F),
    onErrorContainer = Color(0xFFF6CFCB),
    background = Color(0xFF1A1917),
    onBackground = Color(0xFFEDEBE6),
    surface = Color(0xFF22211E),
    onSurface = Color(0xFFEDEBE6),
    surfaceVariant = Color(0xFF2A2825),
    onSurfaceVariant = Color(0xFFA8A29A),
    outline = Color(0xFF45423D),
    outlineVariant = Color(0xFF33312D),
    surfaceContainerLowest = Color(0xFF1A1917),
    surfaceContainerLow = Color(0xFF22211E),
    surfaceContainer = Color(0xFF2A2825),
    surfaceContainerHigh = Color(0xFF2A2825),
    surfaceContainerHighest = Color(0xFF33312D),
    inverseSurface = Color(0xFFEDEBE6),
    inverseOnSurface = Color(0xFF1A1917),
    inversePrimary = Color(0xFFC15F3C),
    scrim = Color(0xFF000000),
)

/** AMOLED variant keeping warm hairline outlines and muted terracotta accent. */
internal fun ColorScheme.amoledSurfaces(): ColorScheme = copy(
    background = Color.Black,
    surface = Color(0xFF0C0B0A),
    surfaceVariant = Color(0xFF1A1917),
    surfaceContainerLowest = Color.Black,
    surfaceContainerLow = Color(0xFF0C0B0A),
    surfaceContainer = Color(0xFF141311),
    surfaceContainerHigh = Color(0xFF1A1917),
    surfaceContainerHighest = Color(0xFF22211E),
    outlineVariant = Color(0xFF2C2A27),
)

/** Semantic status hues tuned for the warm graphite / warm paper palettes. */
class StatusColors(val success: Color, val warning: Color)

internal val StatusLight = StatusColors(
    success = Color(0xFF3E7A50),
    warning = Color(0xFFA8712A),
)

internal val StatusDark = StatusColors(
    success = Color(0xFF6B9E78),
    warning = Color(0xFFD49B54),
)

val LocalStatusColors = staticCompositionLocalOf { StatusDark }
