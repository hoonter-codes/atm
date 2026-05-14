package com.example.atmV1.domain.models

import java.util.Date

class RupayCard(
    override val number: Long,
    override val pin: Int,
    override val expiryDate: Date
) : Card.CreditCard, Card.DebitCard