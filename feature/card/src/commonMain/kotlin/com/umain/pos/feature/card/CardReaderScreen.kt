package com.umain.pos.feature.card

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.umain.pos.designsystem.PosColors
import com.umain.pos.designsystem.PosSpacing
import com.umain.pos.domain.CardReaderState
import com.umain.pos.domain.PaymentProcessor
import com.umain.pos.model.Money
import com.umain.pos.ui.AnimatedAmount
import com.umain.pos.ui.CardArt
import com.umain.pos.ui.CountdownRing
import com.umain.pos.ui.PosAppBar

@Composable
fun CardReaderScreen(
    amount: Money,
    processor: PaymentProcessor,
    onApproved: (txId: String, last4: String) -> Unit,
    onBack: () -> Unit,
) {
    var state by remember { mutableStateOf<CardReaderState>(CardReaderState.Idle) }

    LaunchedEffect(amount) {
        processor.charge(amount).collect { next ->
            state = next
            if (next is CardReaderState.Finalizing) {
                onApproved(next.txId, next.last4)
            }
        }
    }

    val amountColor = if (state is CardReaderState.Approved) PosColors.success else PosColors.onSurface
    val showCard = state !is CardReaderState.Idle && state !is CardReaderState.WaitingForCard

    Column(Modifier.fillMaxSize().background(PosColors.bgApp)) {
        PosAppBar(title = "Charge customer", trailing = "T 19", onBack = onBack)

        Box(Modifier.weight(1f).fillMaxWidth()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                AnimatedAmount(
                    money = amount,
                    color = amountColor,
                    pulse = state is CardReaderState.Approved,
                )
            }
            AnimatedCardOverlay(visible = showCard, state = state)
        }

        Footer(state)
    }
}

@Composable
private fun Footer(state: CardReaderState) {
    val waitSec = (state as? CardReaderState.WaitingForCard)?.secondsLeft
    val caption = when (state) {
        CardReaderState.Idle, is CardReaderState.WaitingForCard -> "Insert, tap or swipe to pay"
        is CardReaderState.Reading -> "Reading card…"
        is CardReaderState.Approved -> "Approved"
        is CardReaderState.Finalizing -> "Finalizing…"
        is CardReaderState.Declined -> "Declined"
    }
    val captionColor = when (state) {
        is CardReaderState.Approved -> PosColors.success
        is CardReaderState.Declined -> PosColors.danger
        else -> PosColors.onSurfaceMuted
    }

    Column(
        modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        if (waitSec != null) {
            CountdownRing(
                progress = waitSec / 5f,
                secondsLeft = waitSec,
                modifier = Modifier.padding(bottom = 12.dp),
            )
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            if (state is CardReaderState.Approved) {
                Icon(Icons.Default.CheckCircle, null, tint = PosColors.success, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
            }
            Text(
                text = caption,
                color = captionColor,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = if (state is CardReaderState.Approved) FontWeight.SemiBold else FontWeight.Medium,
                ),
            )
        }

        Spacer(Modifier.padding(top = 20.dp))
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 48.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                Icons.Default.CreditCard,
                null,
                tint = iconTint(state, accent = PosColors.primary),
                modifier = Modifier.size(28.dp),
            )
            PulsingNfcIcon(active = state is CardReaderState.Idle || state is CardReaderState.WaitingForCard)
        }
    }
}

private fun iconTint(state: CardReaderState, accent: Color): Color = when (state) {
    is CardReaderState.Reading -> accent
    is CardReaderState.Approved -> PosColors.success
    else -> PosColors.onSurface
}

/**
 * Extracted into a BoxScope extension so Kotlin's overload resolver doesn't pick up
 * `ColumnScope.AnimatedVisibility` from the enclosing screen's Column.
 */
@Composable
private fun BoxScope.AnimatedCardOverlay(visible: Boolean, state: CardReaderState) {
    AnimatedVisibility(
        visible = visible,
        enter = slideInVertically(
            animationSpec = tween(durationMillis = 400),
            initialOffsetY = { it / 2 },
        ) + fadeIn(tween(200)),
        modifier = Modifier.align(Alignment.Center).padding(start = 48.dp, top = 40.dp),
    ) {
        CardArt(state = state, modifier = Modifier.size(width = 220.dp, height = 300.dp))
    }
}

@Composable
private fun PulsingNfcIcon(active: Boolean) {
    val transition = rememberInfiniteTransition(label = "nfc-pulse")
    val alpha by transition.animateFloat(
        initialValue = 0.5f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1200), repeatMode = RepeatMode.Reverse),
        label = "nfc-alpha",
    )
    Icon(
        Icons.Default.Wifi,
        contentDescription = null,
        tint = PosColors.onSurface,
        modifier = Modifier
            .size(28.dp)
            .alpha(if (active) alpha else 0.5f)
            .rotate(90f),
    )
}
