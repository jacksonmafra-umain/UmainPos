package com.umain.pos.designsystem

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Design tokens that mirror the Pencil variables in UmainPos.pen 1:1.
 * Keep names in sync when a token changes in either place.
 */
object PosColors {
    val bgApp = Color(0xFF0A0A0B)
    val bgSurface = Color(0xFF17181A)
    val bgElevated = Color(0xFF1F2022)
    val bgKeypadKey = Color(0xFF1A1B1D)

    val onSurface = Color(0xFFFFFFFF)
    val onSurfaceMuted = Color(0xFF9AA0A6)
    val divider = Color(0xFF26272A)

    val primary = Color(0xFF2B7FFF)
    val primaryPressed = Color(0xFF1F63D6)
    val success = Color(0xFF22C55E)
    val danger = Color(0xFFEF4444)
    val warning = Color(0xFFF59E0B)

    val catGreen = Color(0xFF22C55E)
    val catBlue = Color(0xFF3B82F6)
    val catRed = Color(0xFFEF4444)
    val catYellow = Color(0xFFF5C518)
    val catGray = Color(0xFF3F3F42)

    val cardIdle = Color(0xFF2A2D33)
    val cardReading = Color(0xFF3B82F6)
    val cardApproved = Color(0xFF22C55E)
    val cardFinalizing = Color(0xFFF5F5F7)
}

object PosRadius {
    val sm: Dp = 8.dp
    val md: Dp = 12.dp
    val lg: Dp = 16.dp
    val xl: Dp = 20.dp
    val pill: Dp = 999.dp
}

object PosSpacing {
    val x2: Dp = 2.dp
    val x4: Dp = 4.dp
    val x8: Dp = 8.dp
    val x12: Dp = 12.dp
    val x16: Dp = 16.dp
    val x20: Dp = 20.dp
    val x24: Dp = 24.dp
    val x32: Dp = 32.dp
}
