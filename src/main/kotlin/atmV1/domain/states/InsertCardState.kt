package com.example.atmV1.domain.states

import com.example.atmV1.domain.models.Atm
import com.example.atmV1.domain.models.AtmState
import com.example.atmV1.domain.models.Card
import com.example.atmV1.domain.repositories.BankRepo

class InsertCardState(
    var atm: Atm,
    val bankRepo: BankRepo
) : AtmStateActions {


    override fun startTransaction(): String {
        throw IllegalStateException("Cannot start an already started transaction")
    }

    override fun insertCardDetails(card: Card): Boolean {
        this.atm = bankRepo.updateAndValidateCardDetails(atm.id, card)

        when (this.atm.state) {
            this.getState().getNextState() -> {
                println("Please enter the amount")
                return true
            }
            else -> {
                println("You have inserted an invalid card. Canceling transaction...")
                return false
            }
        }
    }

    override fun enterAmountDetails(amount: Int): Boolean {
        throw IllegalStateException("Cannot enter amount without entering card details")
    }

    override fun dispenseCash(): Boolean {
        throw IllegalStateException("Cannot dispense cash without entering card details")
    }

    override fun ejectCard(): Boolean {
        throw IllegalStateException("Cannot eject card without entering card details")
    }

    override fun cancelTransaction(): Boolean {
        println("Canceling transaction...")
        this.atm = bankRepo.cancelTransaction(this.atm.id)
        return true
    }

    override fun getState(): AtmState {
        return AtmState.INSERT_CARD_STATE
    }
}