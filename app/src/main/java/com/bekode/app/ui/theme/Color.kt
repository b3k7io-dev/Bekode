package com.bekode.app.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * Calm Bekode base palettes (BLUE default):
 * - Dark: neutral obsidian (#0F1115) with soft blue accent (#3B8CEC).
 * - Light: soft paper (#F6F8FB) with deeper blue accent (#2B74D6).
 */
internal val LightColors = lightColorScheme(
    primary = Color(0xFF2B74D6),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFDCEAFE),
    onPrimaryContainer = Color(0xFF0C2342),
    secondary = Color(0xFF566070),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFE9EDF3),
    onSecondaryContainer = Color(0xFF14171D),
    tertiary = Color(0xFF4A7EC7),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFE4EEFC),
    onTertiaryContainer = Color(0xFF112645),
    error = Color(0xFFC53D3A),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFBE5E4),
    onErrorContainer = Color(0xFF5E1715),
    background = Color(0xFFF6F8FB),
    onBackground = Color(0xFF13151A),
    surface = Color(0xFFF6F8FB),
    onSurface = Color(0xFF13151A),
    surfaceVariant = Color(0xFFEAEEF4),
    onSurfaceVariant = Color(0xFF596273),
    outline = Color(0xFFC6CDD8),
    outlineVariant = Color(0xFFDDE2EB),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF0F3F8),
    surfaceContainer = Color(0xFFE9EDF4),
    surfaceContainerHigh = Color(0xFFE1E6EE),
    surfaceContainerHighest = Color(0xFFD7DDE7),
    inverseSurface = Color(0xFF181B22),
    inverseOnSurface = Color(0xFFF1F4F9),
    inversePrimary = Color(0xFF6AA7F5),
    scrim = Color(0xFF000000),
)

internal val DarkColors = darkColorScheme(
    primary = Color(0xFF3B8CEC),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFF192B45),
    onPrimaryContainer = Color(0xFFDCEAFE),
    secondary = Color(0xFF8C96A8),
    onSecondary = Color(0xFF0E1014),
    secondaryContainer = Color(0xFF1E232E),
    onSecondaryContainer = Color(0xFFECEFF5),
    tertiary = Color(0xFF6D9DF2),
    onTertiary = Color(0xFF0B162C),
    tertiaryContainer = Color(0xFF1A253B),
    onTertiaryContainer = Color(0xFFDFE8FF),
    error = Color(0xFFE0645E),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFF3B1E1D),
    onErrorContainer = Color(0xFFFAD3D0),
    background = Color(0xFF0F1115),
    onBackground = Color(0xFFECEFF5),
    surface = Color(0xFF0F1115),
    onSurface = Color(0xFFECEFF5),
    surfaceVariant = Color(0xFF191D24),
    onSurfaceVariant = Color(0xFF939BAA),
    outline = Color(0xFF363C49),
    outlineVariant = Color(0xFF262B35),
    surfaceContainerLowest = Color(0xFF0B0D11),
    surfaceContainerLow = Color(0xFF14171D),
    surfaceContainer = Color(0xFF191D24),
    surfaceContainerHigh = Color(0xFF20252E),
    surfaceContainerHighest = Color(0xFF282E38),
    inverseSurface = Color(0xFFECEFF5),
    inverseOnSurface = Color(0xFF121419),
    inversePrimary = Color(0xFF2B74D6),
    scrim = Color(0xFF000000),
)

/** AMOLED variant keeping true black canvas and calm neutral dark containers. */
internal fun ColorScheme.amoledSurfaces(): ColorScheme = copy(
    background = Color.Black,
    surface = Color.Black,
    surfaceVariant = Color(0xFF111318),
    surfaceContainerLowest = Color.Black,
    surfaceContainerLow = Color(0xFF0B0C0F),
    surfaceContainer = Color(0xFF111318),
    surfaceContainerHigh = Color(0xFF181B22),
    surfaceContainerHighest = Color(0xFF21252E),
    outlineVariant = Color(0xFF232732),
)

/** Semantic status hues tuned for dark / light palettes. */
class StatusColors(val success: Color, val warning: Color)

internal val StatusLight = StatusColors(
    success = Color(0xFF1F7A4C),
    warning = Color(0xFFB36B14),
)

internal val StatusDark = StatusColors(
    success = Color(0xFF4CC38A),
    warning = Color(0xFFE5A44D),
)

val LocalStatusColors = staticCompositionLocalOf { StatusDark }
