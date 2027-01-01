package com.bekode.app.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/**
 * Balanced Antigravity corner-radius scale:
 * - extraSmall: 6.dp (inline code chips, micro badges)
 * - small: 12.dp (compact buttons, inputs, icon tiles)
 * - medium: 16.dp (code blocks, diffs, inline cards)
 * - large: 22.dp (grouped settings cards, dialogs, bubbles)
 * - extraLarge: 28.dp (floating composer pill, bottom sheets)
 */
val HarnessShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
)
