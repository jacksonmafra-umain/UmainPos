package com.umain.pos.designsystem

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally

/**
 * Motion spec — mirrors the note annotations next to each screen in UmainPos.pen.
 * Keep both in sync when a timing changes.
 */
object PosMotion {
    const val DurationShort = 120
    const val DurationMedium = 200
    const val DurationLong = 300

    val KeypadPress = spring<Float>(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessHigh)
    val CardEnter = spring<Float>(dampingRatio = 0.6f, stiffness = Spring.StiffnessLow)
    val ApprovedPulse = spring<Float>(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessMedium)

    /** Shared-axis X: new screen slides 24dp from the right with fade. */
    fun screenEnterForward(): EnterTransition =
        slideInHorizontally(
            animationSpec = tween(DurationMedium, easing = FastOutSlowInEasing),
            initialOffsetX = { it / 8 },
        ) + fadeIn(tween(DurationMedium))

    fun screenExitForward(): ExitTransition =
        slideOutHorizontally(
            animationSpec = tween(DurationMedium, easing = FastOutSlowInEasing),
            targetOffsetX = { -it / 8 },
        ) + fadeOut(tween(DurationMedium))

    fun screenEnterBackward(): EnterTransition =
        slideInHorizontally(
            animationSpec = tween(DurationMedium, easing = FastOutSlowInEasing),
            initialOffsetX = { -it / 8 },
        ) + fadeIn(tween(DurationMedium))

    fun screenExitBackward(): ExitTransition =
        slideOutHorizontally(
            animationSpec = tween(DurationMedium, easing = FastOutSlowInEasing),
            targetOffsetX = { it / 8 },
        ) + fadeOut(tween(DurationMedium))
}
