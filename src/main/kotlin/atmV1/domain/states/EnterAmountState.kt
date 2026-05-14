package com.example.atmV1.domain.states

import com.example.atmV1.domain.models.Atm
import com.example.atmV1.domain.models.AtmState
import com.example.atmV1.domain.models.Card
import com.example.atmV1.domain.repositories.BankRepo

class EnterAmountState(
    var atm: Atm,
    val bankRepo: BankRepo
) : AtmStateActions {

    override fun startTransaction(): String {
        throw IllegalStateException("Cannot start an already started transaction")
    }

    override fun insertCardDetails(card: Card): Boolean {
        throw IllegalStateException("A card is already inserted. Please eject the card and try again.")
    }

    override fun enterAmountDetails(amount: Int): Boolean {
        atm = bankRepo.updateAmount(atm.id, amount)

        when (this.atm.state) {
            this.getState().getNextState() -> {
                println("Dispensing cash, please collect it from the atm")
                this.atm.state.getAction(this.atm, bankRepo).ejectCard()
                return true
            }

            else -> {
                println("Please enter a valid amount and try again")
                return false
            }
        }
    }

    override fun dispenseCash(): Boolean {
        throw IllegalStateException("Cannot dispense cash without entering amount")
    }

    override fun ejectCard(): Boolean {
        throw IllegalStateException("Cannot eject card for ongoing transaction")
    }

    override fun cancelTransaction(): Boolean {
        println("Canceling transaction...")
        this.atm = bankRepo.cancelTransaction(this.atm.id)
        return true
    }

    override fun getState(): AtmState {
        return AtmState.ENTER_AMOUNT_STATE
    }
}