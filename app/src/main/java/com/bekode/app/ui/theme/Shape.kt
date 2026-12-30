package com.bekode.app.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/**
 * Tight editorial corner-radius scale (Claude + Linear aesthetic):
 * - extraSmall: 4.dp (badges, micro chips, tiny buttons)
 * - small: 6.dp (buttons, inputs, icon tiles, tool rows)
 * - medium: 8.dp (code blocks, diffs, dialogs, inline containers)
 * - large: 10.dp (user bubble, approval cards, dropdown menus)
 * - extraLarge: 14.dp (bottom sheets)
 */
val HarnessShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(6.dp),
    medium = RoundedCornerShape(8.dp),
    large = RoundedCornerShape(10.dp),
    extraLarge = RoundedCornerShape(14.dp),
)
