package com.umain.pos.domain

import com.umain.pos.model.Money

sealed interface CardReaderState {
    data object Idle : CardReaderState
    data class WaitingForCard(val amount: Money, val secondsLeft: Int) : CardReaderState
    data class Reading(val amount: Money) : CardReaderState
    data class Approved(val amount: Money, val txId: String, val last4: String) : CardReaderState
    data class Finalizing(val amount: Money, val txId: String, val last4: String) : CardReaderState
    data class Declined(val reason: String) : CardReaderState
}
