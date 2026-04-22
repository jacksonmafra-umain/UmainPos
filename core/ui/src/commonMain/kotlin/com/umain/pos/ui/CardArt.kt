package com.umain.pos.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.umain.pos.designsystem.PosColors
import com.umain.pos.designsystem.PosRadius
import com.umain.pos.domain.CardReaderState

/**
 * Animated card art. The fill color crossfades between [CardReaderState] variants
 * over 300ms — matches motion spec §A.4.
 */
@Composable
fun CardArt(
    state: CardReaderState,
    modifier: Modifier = Modifier,
) {
    val targetFill =
        when (state) {
            CardReaderState.Idle -> PosColors.cardIdle
            is CardReaderState.WaitingForCard -> PosColors.cardIdle
            is CardReaderState.Reading -> PosColors.cardReading
            is CardReaderState.Approved -> PosColors.cardApproved
            is CardReaderState.Finalizing -> PosColors.cardFinalizing
            is CardReaderState.Declined -> PosColors.danger
        }
    val foregroundColor = if (state is CardReaderState.Finalizing) Color(0xFF111827) else PosColors.onSurface
    val animated by animateColorAsState(targetFill, tween(300), label = "card-fill")
    val fgAnimated by animateColorAsState(foregroundColor, tween(300), label = "card-fg")

    Column(
        modifier =
            modifier
                .rotate(-14f)
                .background(animated, RoundedCornerShape(PosRadius.lg))
                .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "NEXT",
                color = fgAnimated,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
            )
            Icon(
                Icons.Default.Wifi,
                contentDescription = null,
                tint = fgAnimated,
                modifier = Modifier.size(18.dp).rotate(90f),
            )
        }
        Box(
            modifier =
                Modifier
                    .size(width = 40.dp, height = 32.dp)
                    .background(fgAnimated.copy(alpha = 0.25f), RoundedCornerShape(4.dp)),
        )
    }
}
