package com.umain.pos.feature.payment

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.umain.pos.designsystem.PosColors
import com.umain.pos.designsystem.PosSpacing
import com.umain.pos.model.Currency
import com.umain.pos.model.Money
import com.umain.pos.ui.AnimatedAmount
import com.umain.pos.ui.CurrencyPill
import com.umain.pos.ui.FxRateChip
import com.umain.pos.ui.KeypadKey
import com.umain.pos.ui.PosAppBar
import com.umain.pos.ui.PosPrimaryButton
import com.umain.pos.ui.PosSecondaryButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Tune

@Composable
fun PaymentScreen(
    seedCents: Long,
    onBack: () -> Unit,
    onCharge: (Money) -> Unit,
) {
    var state by remember { mutableStateOf(PaymentState(amountMinor = seedCents)) }

    Column(Modifier.fillMaxSize().background(PosColors.bgApp)) {
        PosAppBar(title = "Charge customer", trailing = "T 19", onBack = onBack)

        AnimatedVisibility(
            visible = state.showCurrencyPicker,
            enter = slideInVertically(tween(150)) { -it } + fadeIn(tween(150)),
            exit = slideOutVertically(tween(150)) { -it } + fadeOut(tween(150)),
        ) {
            CurrencyRow(state) { state = state.setCurrency(it) }
        }

        Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
            AnimatedAmount(state.money)
        }

        Column(
            modifier = Modifier.fillMaxWidth().padding(horizontal = PosSpacing.x16),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            listOf(listOf("1","2","3"), listOf("4","5","6"), listOf("7","8","9")).forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    row.forEach { d ->
                        KeypadKey(
                            label = d,
                            isBackspace = false,
                            onClick = { state = state.pushDigit(d.toInt()) },
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                KeypadKey("00", false, { state = state.pushDoubleZero() }, Modifier.weight(1f))
                KeypadKey("0", false, { state = state.pushDigit(0) }, Modifier.weight(1f))
                KeypadKey(null, true, { state = state.backspace() }, Modifier.weight(1f))
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp, start = 16.dp, end = 16.dp, bottom = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            PosSecondaryButton(
                label = "Split payment",
                leadingIcon = Icons.Default.Tune,
                onClick = { state = state.copy(showCurrencyPicker = !state.showCurrencyPicker) },
                modifier = Modifier.weight(1f),
            )
            PosPrimaryButton(
                label = "Charge " + state.formatted,
                onClick = { onCharge(state.money) },
                modifier = Modifier.weight(1f),
                enabled = state.amountMinor > 0,
            )
        }
    }
}

@Composable
private fun CurrencyRow(state: PaymentState, onPick: (Currency) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp, bottom = 8.dp, start = 16.dp, end = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        CurrencyPill(
            currency = Currency.USD,
            selected = state.currency == Currency.USD,
            onClick = { onPick(Currency.USD) },
            flagColor = PosColors.danger,
        )
        CurrencyPill(
            currency = Currency.EUR,
            selected = state.currency == Currency.EUR,
            onClick = { onPick(Currency.EUR) },
            flagColor = PosColors.primary,
        )
        Spacer(Modifier.weight(1f))
        FxRateChip("1 EUR = 1.17 USD")
    }
}
