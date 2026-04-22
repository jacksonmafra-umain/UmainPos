package com.umain.pos.ui

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.umain.pos.designsystem.PosColors

/**
 * Countdown ring. The [progress] is in `0f..1f` (1 = full, 0 = empty).
 * Tick numerals crossfade on change (§A.4).
 */
@Composable
fun CountdownRing(
    progress: Float,
    secondsLeft: Int,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier.size(84.dp), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.size(84.dp)) {
            val diameter = size.minDimension
            val topLeft =
                androidx.compose.ui.geometry.Offset(
                    (size.width - diameter) / 2f,
                    (size.height - diameter) / 2f,
                )
            drawArc(
                color = PosColors.bgElevated,
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = topLeft,
                size = Size(diameter, diameter),
                style = Stroke(width = 4f),
            )
            drawArc(
                color = PosColors.primary,
                startAngle = -90f,
                sweepAngle = -360f * progress.coerceIn(0f, 1f),
                useCenter = false,
                topLeft = topLeft,
                size = Size(diameter, diameter),
                style = Stroke(width = 4f),
            )
        }
        Crossfade(targetState = secondsLeft, label = "tick") { value ->
            Text(
                text = value.toString(),
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold),
                color = PosColors.onSurface,
            )
        }
    }
}
