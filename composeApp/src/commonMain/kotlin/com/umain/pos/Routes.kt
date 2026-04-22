package com.umain.pos

import com.umain.pos.model.Currency
import kotlinx.serialization.Serializable

/**
 * Typed routes via K2 @Serializable — JetBrains Navigation-Compose 2.8+ supports type-safe routes.
 */
sealed interface Route {
    @Serializable data object Order : Route
    @Serializable data class Payment(val seedCents: Long) : Route
    @Serializable data class Card(val amountMinor: Long, val currency: Currency) : Route
    @Serializable data class Signature(val txId: String, val last4: String, val amountMinor: Long, val currency: Currency) : Route
    @Serializable data class Receipt(val txId: String, val last4: String, val amountMinor: Long, val currency: Currency) : Route
}
