package com.example.atmV1.domain.models

import java.util.Date
import com.fasterxml.jackson.annotation.JsonTypeInfo
import com.fasterxml.jackson.annotation.JsonSubTypes


@JsonTypeInfo(
    use = JsonTypeInfo.Id.NAME,
    include = JsonTypeInfo.As.PROPERTY,
    property = "cardType"
)
@JsonSubTypes(
    JsonSubTypes.Type(value = VisaCard::class, name = "visa"),
    JsonSubTypes.Type(value = RupayCard::class, name = "rupay")
)

sealed interface Card {

    val number: Long
    val pin: Int
    val expiryDate: Date

    interface DebitCard : Card {
        override val number: Long
        override val pin: Int
        override val expiryDate: Date
    }

    interface CreditCard : Card {
        override val number: Long
        override val pin: Int
        override val expiryDate: Date
    }
}