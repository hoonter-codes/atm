package com.example.atmV1.domain.states

import com.example.atmV1.domain.models.Atm
import com.example.atmV1.domain.models.AtmState
import com.example.atmV1.domain.models.Card
import com.example.atmV1.domain.repositories.BankRepo

class ReadyForTransactionState(
    var atm: Atm,
    val bankRepo: BankRepo
) : AtmStateActions {

    override fun startTransaction(): String {
        atm = bankRepo.createTransaction(atm.id)
        println("Transaction started with id: ${atm.transactionDetails?.id}. Please enter your card")
        return atm.transactionDetails?.id ?: throw IllegalStateException("Transaction could not be created")
    }

    override fun insertCardDetails(card: Card): Boolean {
        throw IllegalStateException("Card details can't be inserted before starting transaction")
    }

    override fun enterAmountDetails(amount: Int): Boolean {
        throw IllegalStateException("Amount details can't be inserted before starting transaction")
    }

    override fun dispenseCash(): Boolean {
        throw IllegalStateException("Cash can't be dispensed before starting transaction")
    }

    override fun ejectCard(): Boolean {
        throw IllegalStateException("card can't be ejected before starting transaction")
    }

    override fun cancelTransaction(): Boolean {
        throw IllegalStateException("transaction can't be canceled before starting transaction")
    }

    override fun getState(): AtmState {
        return AtmState.READY_FOR_TRANSACTION_STATE
    }
}