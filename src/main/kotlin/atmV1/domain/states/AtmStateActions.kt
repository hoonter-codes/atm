package com.example.atmV1.domain.states

import com.example.atmV1.domain.models.AtmState
import com.example.atmV1.domain.models.Card

interface AtmStateActions {

    fun startTransaction(): String

    fun insertCardDetails(card: Card): Boolean

    fun enterAmountDetails(amount: Int): Boolean

    fun dispenseCash(): Boolean

    fun ejectCard(): Boolean

    fun cancelTransaction(): Boolean

    fun getState(): AtmState

}

