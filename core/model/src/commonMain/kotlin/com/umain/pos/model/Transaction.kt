package com.umain.pos.model

import kotlinx.datetime.Instant
import kotlinx.serialization.Serializable

@Serializable
data class Transaction(
    val id: String,
    val amount: Money,
    val methodLast4: String,
    val approvedAt: Instant,
    val businessName: String,
    val posId: String,
)
