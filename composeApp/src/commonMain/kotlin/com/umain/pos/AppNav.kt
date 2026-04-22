package com.umain.pos

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.umain.pos.designsystem.PosMotion
import com.umain.pos.domain.PaymentProcessor
import com.umain.pos.feature.card.CardReaderScreen
import com.umain.pos.feature.order.OrderScreen
import com.umain.pos.feature.payment.PaymentScreen
import com.umain.pos.feature.receipt.ReceiptScreen
import com.umain.pos.feature.signature.SignatureScreen
import com.umain.pos.model.Currency
import com.umain.pos.model.Money
import kotlinx.datetime.Clock
import org.koin.compose.koinInject

@Composable
fun AppNav() {
    val nav = rememberNavController()
    val processor: PaymentProcessor = koinInject()

    NavHost(
        navController = nav,
        startDestination = Route.Order,
        enterTransition = { PosMotion.screenEnterForward() },
        exitTransition = { PosMotion.screenExitForward() },
        popEnterTransition = { PosMotion.screenEnterBackward() },
        popExitTransition = { PosMotion.screenExitBackward() },
    ) {
        composable<Route.Order> {
            OrderScreen(onFireOrder = { cents ->
                nav.navigate(Route.Payment(seedCents = cents))
            })
        }
        composable<Route.Payment> { backStack ->
            val r = backStack.toRoute<Route.Payment>()
            PaymentScreen(
                seedCents = r.seedCents,
                onBack = { nav.popBackStack() },
                onCharge = { money ->
                    nav.navigate(Route.Card(money.amountMinor, money.currency))
                },
            )
        }
        composable<Route.Card> { backStack ->
            val r = backStack.toRoute<Route.Card>()
            CardReaderScreen(
                amount = Money(r.amountMinor, r.currency),
                processor = processor,
                onApproved = { txId, last4 ->
                    nav.navigate(Route.Signature(txId, last4, r.amountMinor, r.currency)) {
                        popUpTo(Route.Card(r.amountMinor, r.currency)) { inclusive = true }
                    }
                },
                onBack = { nav.popBackStack() },
            )
        }
        composable<Route.Signature> { backStack ->
            val r = backStack.toRoute<Route.Signature>()
            SignatureScreen(
                onClose = { nav.popBackStack(Route.Order, inclusive = false) },
                onConfirm = {
                    nav.navigate(Route.Receipt(r.txId, r.last4, r.amountMinor, r.currency))
                },
            )
        }
        composable<Route.Receipt> { backStack ->
            val r = backStack.toRoute<Route.Receipt>()
            ReceiptScreen(
                amount = Money(r.amountMinor, r.currency),
                last4 = r.last4,
                posId = "8214994",
                businessName = "Muyog Superstores",
                timestamp = Clock.System.now().toString().substring(0, 16),
                onDone = { nav.popBackStack(Route.Order, inclusive = false) },
                onEmail = { /* no-op for demo */ },
            )
        }
    }
}

/** Convenience — the currency is only stringly-serializable in nav args via toRoute; wrapper above avoids that. */
@Suppress("unused")
private fun Currency.codeString() = code
