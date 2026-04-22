package com.umain.pos.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import com.umain.pos.designsystem.PosColors
import com.umain.pos.model.Money

/**
 * Animated amount — per-digit slide/fade on text change + color animation + optional scale pulse.
 * Matches motion spec §A.4 for keypad entry and the approved-state color transition.
 */
@Composable
fun AnimatedAmount(
    money: Money,
    modifier: Modifier = Modifier,
    color: Color = PosColors.onSurface,
    pulse: Boolean = false,
) {
    val animatedColor by animateColorAsState(color, tween(durationMillis = 300), label = "amount-color")
    val scale by animateFloatPulse(if (pulse) 1.04f else 1f)
    Box(modifier = modifier.scale(scale), contentAlignment = Alignment.Center) {
        AnimatedContent(
            targetState = money.format(),
            transitionSpec = {
                (slideInVertically(tween(80)) { it / 4 } + fadeIn(tween(80))) togetherWith
                    (slideOutVertically(tween(80)) { -it / 4 } + fadeOut(tween(80)))
            },
            label = "amount-content",
        ) { text ->
            Text(
                text = text,
                style = MaterialTheme.typography.displayLarge,
                color = animatedColor,
            )
        }
    }
}

@Composable
private fun animateFloatPulse(target: Float): androidx.compose.runtime.State<Float> =
    androidx.compose.animation.core.animateFloatAsState(
        targetValue = target,
        animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessMedium),
        label = "amount-pulse",
    )
