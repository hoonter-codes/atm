package com.example.atmV1.domain.states

import com.example.atmV1.domain.models.Atm
import com.example.atmV1.domain.models.AtmState
import com.example.atmV1.domain.models.Card
import com.example.atmV1.domain.repositories.BankRepo

class EjectCardState(
    var atm: Atm,
    val bankRepo: BankRepo
) : AtmStateActions {
    override fun startTransaction(): String {
        throw IllegalStateException("Cash already dispensed")
    }

    override fun insertCardDetails(card: Card): Boolean {
        throw IllegalStateException("Cash already dispensed")
    }

    override fun enterAmountDetails(amount: Int): Boolean {
        throw IllegalStateException("Cash already dispensed")
    }

    override fun dispenseCash(): Boolean {
        throw IllegalStateException("Cash already dispensed")
    }

    override fun ejectCard(): Boolean {
        println("Transaction details: ${atm.transactionDetails}. Please collect your card.")
        atm = bankRepo.resetTransactionDetails(atm.id)
        return true
    }

    override fun cancelTransaction(): Boolean {
        throw IllegalStateException("Cannot cancel transaction after dispensing cash")
    }

    override fun getState(): AtmState {
        return AtmState.EJECT_CARD_STATE
    }

}