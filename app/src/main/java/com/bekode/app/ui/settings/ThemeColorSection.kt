package com.bekode.app.ui.settings

import android.os.Build
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.bekode.app.R
import com.bekode.app.data.ThemeMode
import com.bekode.app.data.ThemePalette
import com.bekode.app.ui.theme.amoledSurfaces
import com.bekode.app.ui.theme.colorScheme
import com.bekode.app.ui.theme.expressiveEffectsSpec
import java.util.Locale

@Composable
internal fun ThemeColorSection(
    palette: ThemePalette,
    useWallpaper: Boolean,
    themeMode: ThemeMode,
    onWallpaperChange: (Boolean) -> Unit,
    onPaletteChange: (ThemePalette) -> Unit,
    presetActive: Boolean = true,
) {
    val colors = MaterialTheme.colorScheme
    val dark = colors.surface.luminance() < .5f
    val wallpaperAvailable = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
    val context = LocalContext.current
    val wallpaper = if (wallpaperAvailable) {
        if (dark) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
    } else palette.colorScheme(dark)
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Row(
            Modifier.fillMaxWidth()
                .settingsAnchor(R.string.theme_wallpaper_colors)
                .toggleable(
                    value = useWallpaper && wallpaperAvailable,
                    enabled = wallpaperAvailable,
                    role = Role.Switch,
                    onValueChange = onWallpaperChange,
                )
                .padding(vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            PaletteSwatch(wallpaper, Modifier.size(36.dp))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(stringResource(R.string.theme_wallpaper_colors), style = MaterialTheme.typography.titleSmall)
                Text(
                    stringResource(if (wallpaperAvailable) R.string.theme_wallpaper_hint else R.string.theme_wallpaper_unavailable),
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.onSurfaceVariant,
                )
            }
            Switch(checked = useWallpaper && wallpaperAvailable, onCheckedChange = null, enabled = wallpaperAvailable)
        }
        Text(
            stringResource(R.string.theme_color_palette),
            modifier = Modifier.fillMaxWidth().settingsAnchor(R.string.theme_color_palette),
            style = MaterialTheme.typography.titleSmall,
        )
        Row(
            Modifier.fillMaxWidth().selectableGroup(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            ThemePalette.entries.forEach { option ->
                val scheme = option.colorScheme(dark).let {
                    if (themeMode == ThemeMode.AMOLED) it.amoledSurfaces() else it
                }
                val selected = presetActive && palette == option && (!useWallpaper || !wallpaperAvailable)
                PaletteChoice(
                    palette = option,
                    scheme = scheme,
                    selected = selected,
                    onClick = { onPaletteChange(option) },
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

@Composable
private fun PaletteChoice(
    palette: ThemePalette,
    scheme: ColorScheme,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier,
) {
    val colors = MaterialTheme.colorScheme
    val background by animateColorAsState(
        if (selected) colors.surfaceContainerHigh else Color.Transparent,
        expressiveEffectsSpec(),
        label = "Palette background",
    )
    val ring by animateColorAsState(
        if (selected) scheme.primary else Color.Transparent,
        expressiveEffectsSpec(),
        label = "Palette ring",
    )
    Surface(
        modifier = modifier.selectable(selected = selected, role = Role.RadioButton, onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        color = background,
    ) {
        Column(
            Modifier.padding(horizontal = 4.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Surface(
                shape = CircleShape,
                color = Color.Transparent,
                border = if (selected) BorderStroke(2.dp, ring) else null,
            ) {
                Box(Modifier.padding(3.dp).size(34.dp), contentAlignment = Alignment.Center) {
                    PaletteSwatch(scheme, Modifier.fillMaxSize())
                    if (selected) {
                        Surface(
                            shape = CircleShape,
                            color = scheme.primary,
                            contentColor = scheme.onPrimary,
                            modifier = Modifier.size(20.dp),
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(Icons.Rounded.Check, null, Modifier.size(13.dp))
                            }
                        }
                    }
                }
            }
            Text(
                palette.shortLabel(),
                style = MaterialTheme.typography.labelSmall,
                color = if (selected) colors.onSurface else colors.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Composable
internal fun PaletteSwatch(scheme: ColorScheme, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        drawArc(scheme.primary, 180f, 180f, useCenter = true)
        drawArc(scheme.secondaryContainer, 0f, 90f, useCenter = true)
        drawArc(scheme.tertiary, 90f, 90f, useCenter = true)
    }
}

private fun ThemePalette.shortLabel(): String {
    val ru = Locale.getDefault().language.startsWith("ru")
    return when (this) {
        ThemePalette.BLUE -> if (ru) "Синий" else "Blue"
        ThemePalette.MONOCHROME -> if (ru) "Моно" else "Mono"
        ThemePalette.RED -> if (ru) "Красный" else "Red"
        ThemePalette.GREEN -> if (ru) "Зелёный" else "Green"
        ThemePalette.YELLOW -> if (ru) "Жёлтый" else "Yellow"
    }
}

/** Reuses guaranteed existing R.string.theme_palette_* keys so builds never fail on missing strings. */
internal fun ThemePalette.labelRes(): Int = when (this) {
    ThemePalette.BLUE -> R.string.theme_palette_blue
    ThemePalette.MONOCHROME -> R.string.theme_palette_slate
    ThemePalette.RED -> R.string.theme_palette_coral
    ThemePalette.GREEN -> R.string.theme_palette_forest
    ThemePalette.YELLOW -> R.string.theme_palette_amber
}
