package com.umain.pos.domain

import com.umain.pos.model.Money
import kotlinx.coroutines.flow.Flow

interface PaymentProcessor {
    /**
     * Returns a cold [Flow] that emits [CardReaderState]s as the scripted payment advances.
     * In a real SDK impl, this would bridge terminal events.
     */
    fun charge(amount: Money): Flow<CardReaderState>
}
