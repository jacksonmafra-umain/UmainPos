package com.umain.pos.feature.payment

import com.umain.pos.model.Currency
import com.umain.pos.model.Money

/** Observable UI state for the charge screen. Kept simple — no VM here; the composable owns state. */
data class PaymentState(
    val amountMinor: Long = 0L,
    val currency: Currency = Currency.Default,
    val showCurrencyPicker: Boolean = false,
) {
    val money: Money get() = Money(amountMinor, currency)
    val formatted: String get() = money.format()
}

/** Handles keypad digit taps — mirrors the in-screen Amount animated component. */
fun PaymentState.pushDigit(digit: Int): PaymentState {
    val next = amountMinor * 10 + digit
    // Cap at £999,999.99 so the UI doesn't overflow the display
    if (next > 99_999_999) return this
    return copy(amountMinor = next)
}

fun PaymentState.pushDoubleZero(): PaymentState = pushDigit(0).pushDigit(0)

fun PaymentState.backspace(): PaymentState = copy(amountMinor = amountMinor / 10)

fun PaymentState.setCurrency(currency: Currency): PaymentState = copy(currency = currency)
