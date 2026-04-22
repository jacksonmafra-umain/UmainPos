package com.umain.pos.feature.receipt

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Email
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
import androidx.compose.ui.draw.scale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.umain.pos.designsystem.PosColors
import com.umain.pos.designsystem.PosSpacing
import com.umain.pos.model.Money
import com.umain.pos.ui.PosPrimaryButton
import com.umain.pos.ui.PosSecondaryButton
import kotlinx.coroutines.delay

@Composable
fun ReceiptScreen(
    amount: Money,
    last4: String,
    posId: String,
    businessName: String,
    timestamp: String,
    onDone: () -> Unit,
    onEmail: () -> Unit,
) {
    // Spring scale-in for the success check + staggered meta rows.
    var appeared by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { appeared = true }
    val checkScale by animateFloatAsState(
        if (appeared) 1f else 0f,
        animationSpec = spring(dampingRatio = 0.55f, stiffness = Spring.StiffnessMedium),
        label = "check-scale",
    )

    Column(Modifier.fillMaxSize().background(PosColors.bgApp)) {
        Box(Modifier.fillMaxWidth().height(52.dp), contentAlignment = Alignment.Center) {
            Text("Payment complete", color = PosColors.onSurface, style = MaterialTheme.typography.titleLarge)
        }

        Column(
            modifier = Modifier.fillMaxWidth().padding(top = 40.dp, bottom = 16.dp, start = 24.dp, end = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(96.dp)
                    .scale(checkScale)
                    .background(PosColors.success, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Icon(Icons.Default.Check, null, tint = PosColors.onSurface, modifier = Modifier.size(52.dp))
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Approved", color = PosColors.onSurfaceMuted, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold))
                Spacer(Modifier.padding(top = 6.dp))
                Text(amount.format(), color = PosColors.onSurface, style = MaterialTheme.typography.displayMedium)
            }
        }

        Column(
            modifier = Modifier.fillMaxWidth().padding(top = 24.dp, start = 20.dp, end = 20.dp),
        ) {
            val rows = listOf(
                "Business" to businessName,
                "Method" to "VISA •• $last4",
                "POS ID" to posId,
                "Time" to timestamp,
            )
            rows.forEachIndexed { index, (label, value) ->
                AnimatedVisibility(
                    visible = appeared,
                    enter = fadeIn(tween(200, delayMillis = 40 * index)) +
                        slideInVertically(tween(200, delayMillis = 40 * index)) { it / 4 },
                ) {
                    MetaRow(label, value, showDivider = index < rows.lastIndex)
                }
            }
        }

        Spacer(Modifier.weight(1f))

        Column(
            modifier = Modifier.fillMaxWidth().padding(top = 24.dp, start = 20.dp, end = 20.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            PosSecondaryButton(
                label = "Email receipt",
                leadingIcon = Icons.Default.Email,
                onClick = onEmail,
                modifier = Modifier.fillMaxWidth(),
            )
            PosPrimaryButton(
                label = "Done",
                onClick = onDone,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

@Composable
private fun MetaRow(label: String, value: String, showDivider: Boolean) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = PosSpacing.x12),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(label, color = PosColors.onSurfaceMuted, style = MaterialTheme.typography.labelMedium)
            Text(value, color = PosColors.onSurface, style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold))
        }
        if (showDivider) Spacer(Modifier.fillMaxWidth().height(1.dp).background(PosColors.divider))
    }
}
