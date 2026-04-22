package com.umain.pos.designsystem

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val posColorScheme = darkColorScheme(
    background = PosColors.bgApp,
    surface = PosColors.bgSurface,
    surfaceVariant = PosColors.bgElevated,
    primary = PosColors.primary,
    onPrimary = PosColors.onSurface,
    onBackground = PosColors.onSurface,
    onSurface = PosColors.onSurface,
    onSurfaceVariant = PosColors.onSurfaceMuted,
    error = PosColors.danger,
    outline = PosColors.divider,
)

private val posTypography = Typography(
    displayLarge = TextStyle(fontSize = 68.sp, fontWeight = FontWeight.SemiBold, letterSpacing = (-2).sp),
    displayMedium = TextStyle(fontSize = 44.sp, fontWeight = FontWeight.Bold, letterSpacing = (-1).sp),
    headlineSmall = TextStyle(fontSize = 20.sp, fontWeight = FontWeight.SemiBold),
    titleLarge = TextStyle(fontSize = 17.sp, fontWeight = FontWeight.SemiBold),
    titleMedium = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.SemiBold),
    bodyLarge = TextStyle(fontSize = 15.sp, fontWeight = FontWeight.Medium),
    bodyMedium = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.Normal),
    labelMedium = TextStyle(fontSize = 13.sp, fontWeight = FontWeight.Medium),
    labelSmall = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.Medium),
)

@Composable
fun UmainPosTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = posColorScheme, typography = posTypography, content = content)
}
