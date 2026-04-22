package com.umain.pos.model

import kotlinx.serialization.Serializable

@Serializable
enum class Currency(val code: String, val symbol: String, val flagEmoji: String) {
    USD("USD", "$", "🇺🇸"),
    EUR("EUR", "€", "🇪🇺"),
    GBP("GBP", "£", "🇬🇧"),
    ;

    companion object {
        val Default: Currency = EUR
    }
}
