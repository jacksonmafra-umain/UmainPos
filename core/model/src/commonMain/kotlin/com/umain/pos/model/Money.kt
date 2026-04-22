package com.umain.pos.model

import kotlin.math.absoluteValue
import kotlinx.serialization.Serializable

/**
 * Minor-unit amount (e.g. 5400 cents) + [Currency]. Stored as integer minor units to avoid
 * floating-point rounding in a payment flow.
 */
@Serializable
data class Money(val amountMinor: Long, val currency: Currency) {

    operator fun plus(other: Money): Money {
        require(currency == other.currency) { "Currency mismatch: $currency vs ${other.currency}" }
        return Money(amountMinor + other.amountMinor, currency)
    }

    fun format(): String {
        val sign = if (amountMinor < 0) "-" else ""
        val abs = amountMinor.absoluteValue
        val whole = abs / 100
        val fraction = abs % 100
        val fractionPadded = fraction.toString().padStart(2, '0')
        return "$sign${currency.symbol} $whole.$fractionPadded"
    }

    companion object {
        fun zero(currency: Currency = Currency.Default) = Money(0, currency)
        fun of(major: Int, minor: Int, currency: Currency = Currency.Default) =
            Money(major * 100L + minor, currency)
    }
}
