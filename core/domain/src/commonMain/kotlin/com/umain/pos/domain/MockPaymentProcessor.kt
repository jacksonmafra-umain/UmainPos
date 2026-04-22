package com.umain.pos.domain

import com.umain.pos.model.Money
import kotlin.random.Random
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

/**
 * Scripted demo state machine:
 *   Idle → WaitingForCard (5s countdown) → Reading (800ms) → Approved (600ms) → Finalizing (500ms)
 *
 * Registered in [domainModule] (plain Koin DSL).
 */
class MockPaymentProcessor : PaymentProcessor {
    override fun charge(amount: Money): Flow<CardReaderState> = flow {
        emit(CardReaderState.Idle)
        for (sec in 5 downTo 1) {
            emit(CardReaderState.WaitingForCard(amount, sec))
            delay(1000)
        }
        emit(CardReaderState.Reading(amount))
        delay(800)
        val txId = "TX-${Random.nextInt(10_000_000, 99_999_999)}"
        val last4 = (1000..9999).random().toString()
        emit(CardReaderState.Approved(amount, txId, last4))
        delay(600)
        emit(CardReaderState.Finalizing(amount, txId, last4))
        delay(500)
    }
}
