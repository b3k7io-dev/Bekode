package com.bekode.app.ui.common

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Lightweight, zero-blur "Liquid Glass" visual tokens and modifiers.
 *
 * Uses translucent palette-derived gradients, a top-left specular gleam,
 * soft inner bottom shading, a light shadow backing, and a thin
 * primary->outline rim instead of RenderEffect / offscreen blurs so
 * scrolling stays smooth on entry-level GPUs.
 */
object LiquidGlassTokens {
    @Composable
    fun activeIndicator(dark: Boolean): Color =
        MaterialTheme.colorScheme.primary

    @Composable
    fun mutedContent(dark: Boolean): Color =
        MaterialTheme.colorScheme.onSurfaceVariant

    @Composable
    fun fillBrush(dark: Boolean, elevated: Boolean = false): Brush {
        val scheme = MaterialTheme.colorScheme
        return if (dark) {
            val baseTop = if (elevated) scheme.surfaceContainerHigh else scheme.surfaceContainer
            val baseBottom = if (elevated) scheme.surfaceContainer else scheme.surface
            val top = lerp(baseTop, scheme.onSurface, if (elevated) 0.09f else 0.06f)
                .copy(alpha = if (elevated) 0.80f else 0.66f)
            val bottom = lerp(baseBottom, Color.Black, 0.14f)
                .copy(alpha = if (elevated) 0.86f else 0.76f)
            Brush.verticalGradient(listOf(top, bottom))
        } else {
            val top = lerp(scheme.surfaceContainerLowest, Color.White, 0.35f)
                .copy(alpha = if (elevated) 0.90f else 0.76f)
            val bottom = (if (elevated) scheme.surfaceContainerLow else scheme.surfaceContainer)
                .copy(alpha = if (elevated) 0.82f else 0.68f)
            Brush.verticalGradient(listOf(top, bottom))
        }
    }

    @Composable
    fun activePillBrush(dark: Boolean): Brush {
        val scheme = MaterialTheme.colorScheme
        return if (dark) {
            Brush.verticalGradient(
                listOf(
                    lerp(scheme.onSurface, scheme.primary, 0.18f).copy(alpha = 0.22f),
                    scheme.primary.copy(alpha = 0.08f),
                ),
            )
        } else {
            Brush.verticalGradient(
                listOf(
                    scheme.surfaceContainerLowest.copy(alpha = 0.96f),
                    lerp(scheme.surfaceContainerLow, scheme.primaryContainer, 0.35f).copy(alpha = 0.90f),
                ),
            )
        }
    }

    @Composable
    fun borderBrush(dark: Boolean, strong: Boolean = false): Brush {
        val scheme = MaterialTheme.colorScheme
        val start = scheme.primary.copy(
            alpha = if (strong) (if (dark) 0.56f else 0.48f) else (if (dark) 0.30f else 0.24f),
        )
        val mid = scheme.onSurface.copy(
            alpha = if (strong) (if (dark) 0.18f else 0.12f) else (if (dark) 0.10f else 0.07f),
        )
        val end = scheme.outline.copy(
            alpha = if (strong) (if (dark) 0.44f else 0.38f) else (if (dark) 0.24f else 0.18f),
        )
        return Brush.linearGradient(listOf(start, mid, end))
    }
}

@Composable
fun isLiquidDarkTheme(): Boolean = MaterialTheme.colorScheme.background.luminance() < 0.5f

/**
 * Applies a depth-layered translucent glass surface with zero RenderEffect/blur:
 * subtle elevation backing, translucent fill gradient, top highlight wash,
 * top-left specular gleam, soft bottom inner edge shadow, and a thin
 * primary->outline gradient rim.
 */
@Composable
fun Modifier.liquidGlass(
    shape: Shape,
    elevated: Boolean = false,
    strongBorder: Boolean = false,
    borderWidth: Dp = 0.85.dp,
    depth: Boolean = true,
): Modifier {
    val dark = isLiquidDarkTheme()
    val scheme = MaterialTheme.colorScheme
    val fill = LiquidGlassTokens.fillBrush(dark, elevated)
    val rim = LiquidGlassTokens.borderBrush(dark, strongBorder)
    val topWashColor = if (dark) {
        scheme.onSurface.copy(alpha = if (elevated) 0.11f else 0.08f)
    } else {
        Color.White.copy(alpha = if (elevated) 0.52f else 0.36f)
    }
    val gleamColor = if (dark) {
        lerp(Color.White, scheme.primary, 0.20f).copy(alpha = if (elevated) 0.20f else 0.13f)
    } else {
        Color.White.copy(alpha = if (elevated) 0.58f else 0.42f)
    }
    val innerShadowColor = Color.Black.copy(
        alpha = if (dark) (if (elevated) 0.30f else 0.22f) else (if (elevated) 0.09f else 0.06f),
    )
    return this
        .graphicsLayer {
            shadowElevation = if (depth) (if (elevated) 3.dp else 1.5.dp).toPx() else 0f
            this.shape = shape
            clip = true
        }
        .drawWithCache {
            val w = size.width.coerceAtLeast(1f)
            val h = size.height.coerceAtLeast(1f)
            val topHighlight = Brush.verticalGradient(
                colors = listOf(topWashColor, Color.Transparent),
                startY = 0f,
                endY = h * 0.46f,
            )
            val specularGleam = if (depth) {
                Brush.radialGradient(
                    colors = listOf(gleamColor, Color.Transparent),
                    center = Offset(w * 0.18f, h * 0.06f),
                    radius = (maxOf(w, h) * 0.72f).coerceAtLeast(1f),
                )
            } else {
                null
            }
            val bottomInnerShadow = if (depth) {
                Brush.verticalGradient(
                    colors = listOf(Color.Transparent, innerShadowColor),
                    startY = h * 0.68f,
                    endY = h,
                )
            } else {
                null
            }
            onDrawBehind {
                drawRect(brush = fill)
                drawRect(brush = topHighlight)
                if (specularGleam != null) drawRect(brush = specularGleam)
                if (bottomInnerShadow != null) drawRect(brush = bottomInnerShadow)
            }
        }
        .border(borderWidth, rim, shape)
}

/**
 * Palette-aware ambient backdrop with soft translucent silk waves and radial light.
 * Derived strictly from MaterialTheme.colorScheme so MONOCHROME stays neutral grey
 * and accented palettes carry a subtle tint without harsh neon saturation.
 * Drawn in a single lightweight pass with no offscreen compositing or blur.
 */
@Composable
fun Modifier.liquidAmbientBackdrop(): Modifier {
    val dark = isLiquidDarkTheme()
    val scheme = MaterialTheme.colorScheme
    val bgColor = scheme.background
    val primary = scheme.primary
    val secondary = scheme.secondary
    val waveBackBase = lerp(scheme.surfaceContainer, primary, if (dark) 0.07f else 0.06f)
    val waveFrontBase = lerp(scheme.surfaceContainerHigh, secondary, if (dark) 0.06f else 0.05f)
    return this.drawWithCache {
        val w = size.width
        val h = size.height
        if (dark) {
            val upperGlow = Brush.radialGradient(
                colors = listOf(primary.copy(alpha = 0.17f), Color.Transparent),
                center = Offset(w * 0.80f, h * 0.08f),
                radius = (w * 1.12f).coerceAtLeast(1f),
            )
            val upperWave = Path().apply {
                moveTo(0f, h * 0.22f)
                cubicTo(w * 0.28f, h * 0.10f, w * 0.55f, h * 0.34f, w, h * 0.24f)
                lineTo(w, h * 0.58f)
                cubicTo(w * 0.62f, h * 0.50f, w * 0.30f, h * 0.72f, 0f, h * 0.62f)
                close()
            }
            val upperWaveBrush = Brush.verticalGradient(
                colors = listOf(
                    waveBackBase.copy(alpha = 0.62f),
                    bgColor.copy(alpha = 0.04f),
                ),
                startY = h * 0.12f,
                endY = h * 0.72f,
            )
            val lowerWave = Path().apply {
                moveTo(0f, h * 0.54f)
                cubicTo(w * 0.32f, h * 0.44f, w * 0.62f, h * 0.68f, w, h * 0.56f)
                lineTo(w, h)
                lineTo(0f, h)
                close()
            }
            val lowerWaveBrush = Brush.verticalGradient(
                colors = listOf(
                    waveFrontBase.copy(alpha = 0.52f),
                    bgColor,
                ),
                startY = h * 0.44f,
                endY = h,
            )
            val bottomGlow = Brush.radialGradient(
                colors = listOf(secondary.copy(alpha = 0.11f), Color.Transparent),
                center = Offset(w * 0.5f, h * 0.96f),
                radius = (w * 0.80f).coerceAtLeast(1f),
            )
            onDrawBehind {
                drawRect(bgColor)
                drawRect(brush = upperGlow)
                drawPath(path = upperWave, brush = upperWaveBrush)
                drawPath(path = lowerWave, brush = lowerWaveBrush)
                drawRect(brush = bottomGlow)
            }
        } else {
            val upperGlow = Brush.radialGradient(
                colors = listOf(primary.copy(alpha = 0.11f), Color.Transparent),
                center = Offset(w * 0.82f, h * 0.08f),
                radius = (w * 1.12f).coerceAtLeast(1f),
            )
            val upperLeftGlow = Brush.radialGradient(
                colors = listOf(secondary.copy(alpha = 0.07f), Color.Transparent),
                center = Offset(w * 0.14f, h * 0.24f),
                radius = (w * 0.82f).coerceAtLeast(1f),
            )
            val wave = Path().apply {
                moveTo(0f, h * 0.58f)
                cubicTo(w * 0.35f, h * 0.48f, w * 0.65f, h * 0.72f, w, h * 0.60f)
                lineTo(w, h)
                lineTo(0f, h)
                close()
            }
            val waveBrush = Brush.verticalGradient(
                colors = listOf(
                    waveBackBase.copy(alpha = 0.62f),
                    bgColor,
                ),
                startY = h * 0.48f,
                endY = h,
            )
            onDrawBehind {
                drawRect(bgColor)
                drawRect(brush = upperGlow)
                drawRect(brush = upperLeftGlow)
                drawPath(path = wave, brush = waveBrush)
            }
        }
    }
}

/**
 * Crisp short centered indicator bar under active tabs and floating nav items.
 */
@Composable
fun GlassActiveUnderline(
    visible: Boolean,
    modifier: Modifier = Modifier,
    width: Dp = 28.dp,
    height: Dp = 2.5.dp,
) {
    val dark = isLiquidDarkTheme()
    val color = LiquidGlassTokens.activeIndicator(dark)
    val progress by animateFloatAsState(if (visible) 1f else 0f, tween(200), label = "glass underline")
    Box(
        modifier
            .width(width)
            .height(height)
            .graphicsLayer {
                alpha = progress
                scaleX = 0.4f + 0.6f * progress
            }
            .background(color, CircleShape),
    )
}

/**
 * Draws the exact Bekode geometric "B" mark scaled into a target box inside a Canvas DrawScope.
 */
internal fun DrawScope.drawBekodeMark(
    topLeft: Offset,
    boxSize: Size,
    brush: Brush,
) {
    val sx = boxSize.width / 24f
    val sy = boxSize.height / 24f
    fun makePath(vararg pts: Float) = Path().apply {
        moveTo(topLeft.x + pts[0] * sx, topLeft.y + pts[1] * sy)
        var i = 2
        while (i < pts.size) {
            lineTo(topLeft.x + pts[i] * sx, topLeft.y + pts[i + 1] * sy)
            i += 2
        }
        close()
    }
    drawPath(makePath(4.0f, 19.8f, 7.4f, 19.8f, 10.4f, 4.2f, 7.0f, 4.2f), brush = brush)
    drawPath(makePath(12.2f, 4.2f, 16.8f, 4.2f, 20.6f, 7.7f, 16.2f, 11.2f, 10.85f, 11.2f, 14.8f, 7.7f), brush = brush)
    drawPath(makePath(10.55f, 12.8f, 16.0f, 12.8f, 20.4f, 16.3f, 15.6f, 19.8f, 9.2f, 19.8f, 14.4f, 16.3f), brush = brush)
}

/**
 * Translucent frosted glass folder emblem with an orbital ring and embedded Bekode "B" mark,
 * used as the calm empty state on the sidebar/home view. Colors follow MaterialTheme.colorScheme.
 */
@Composable
fun GlassEmptyFolderMark(
    modifier: Modifier = Modifier,
    size: Dp = 156.dp,
) {
    val dark = isLiquidDarkTheme()
    val scheme = MaterialTheme.colorScheme
    val strokeTop = if (dark) scheme.onSurface.copy(alpha = 0.28f) else scheme.outline.copy(alpha = 0.42f)
    val strokeBottom = scheme.primary.copy(alpha = if (dark) 0.26f else 0.22f)
    val fillTop = lerp(scheme.surfaceContainerHigh, scheme.primary, 0.08f).copy(alpha = if (dark) 0.48f else 0.62f)
    val fillBottom = scheme.surfaceContainerLowest.copy(alpha = if (dark) 0.62f else 0.74f)
    val backTab = lerp(scheme.surfaceContainer, scheme.secondary, 0.06f).copy(alpha = if (dark) 0.50f else 0.58f)
    val orbitColor = lerp(scheme.outline, scheme.primary, 0.35f).copy(alpha = if (dark) 0.36f else 0.28f)
    val markBrush = Brush.verticalGradient(
        listOf(
            scheme.onSurfaceVariant.copy(alpha = if (dark) 0.80f else 0.76f),
            lerp(scheme.onSurfaceVariant, scheme.primary, 0.32f).copy(alpha = if (dark) 0.60f else 0.56f),
        ),
    )

    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height

        // Back half of the tilted orbital ring.
        rotate(degrees = -18f, pivot = Offset(w * 0.5f, h * 0.52f)) {
            drawOval(
                brush = Brush.horizontalGradient(
                    listOf(orbitColor.copy(alpha = 0.08f), orbitColor, orbitColor.copy(alpha = 0.24f))
                ),
                topLeft = Offset(w * 0.04f, h * 0.34f),
                size = Size(w * 0.92f, h * 0.36f),
                style = Stroke(width = 1.2.dp.toPx()),
            )
            // Soft halo fill inside the ellipse.
            drawOval(
                brush = Brush.radialGradient(
                    listOf(orbitColor.copy(alpha = 0.14f), Color.Transparent),
                    center = Offset(w * 0.5f, h * 0.52f),
                    radius = w * 0.46f,
                ),
                topLeft = Offset(w * 0.04f, h * 0.34f),
                size = Size(w * 0.92f, h * 0.36f),
            )
        }

        // Folder rear sheet with tab.
        val backPath = Path().apply {
            val l = w * 0.23f
            val r = w * 0.73f
            val t = h * 0.27f
            val b = h * 0.74f
            val cr = w * 0.055f
            moveTo(l, t + cr)
            quadraticTo(l, t, l + cr, t)
            lineTo(l + w * 0.14f, t)
            lineTo(l + w * 0.20f, t + h * 0.06f)
            lineTo(r - cr, t + h * 0.06f)
            quadraticTo(r, t + h * 0.06f, r, t + h * 0.06f + cr)
            lineTo(r, b - cr)
            quadraticTo(r, b, r - cr, b)
            lineTo(l + cr, b)
            quadraticTo(l, b, l, b - cr)
            close()
        }
        drawPath(backPath, color = backTab)
        drawPath(
            backPath,
            brush = Brush.verticalGradient(listOf(strokeTop.copy(alpha = 0.7f), strokeBottom.copy(alpha = 0.4f))),
            style = Stroke(width = 1.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round),
        )

        // Front translucent glass folder plate, slightly tilted forward for depth.
        val frontPath = Path().apply {
            val l = w * 0.25f
            val r = w * 0.78f
            val t = h * 0.36f
            val b = h * 0.77f
            val cr = w * 0.06f
            moveTo(l, t + cr)
            quadraticTo(l, t, l + cr, t)
            lineTo(r - cr, t + h * 0.025f)
            quadraticTo(r, t + h * 0.025f, r, t + h * 0.025f + cr)
            lineTo(r, b - cr)
            quadraticTo(r, b, r - cr, b)
            lineTo(l + cr, b - h * 0.025f)
            quadraticTo(l, b - h * 0.025f, l, b - h * 0.025f - cr)
            close()
        }
        drawPath(
            frontPath,
            brush = Brush.verticalGradient(listOf(fillTop, fillBottom), startY = h * 0.36f, endY = h * 0.78f),
        )
        drawPath(
            frontPath,
            brush = Brush.linearGradient(
                listOf(strokeTop, strokeBottom),
                start = Offset(w * 0.25f, h * 0.36f),
                end = Offset(w * 0.78f, h * 0.77f),
            ),
            style = Stroke(width = 1.25.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round),
        )

        // Embedded Bekode "B" mark centered inside the frosted front sheet.
        val markSize = Size(w * 0.22f, h * 0.22f)
        drawBekodeMark(
            topLeft = Offset(w * 0.415f, h * 0.46f),
            boxSize = markSize,
            brush = markBrush,
        )
    }
}
