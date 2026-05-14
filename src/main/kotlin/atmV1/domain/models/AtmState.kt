package com.example.atmV1.domain.models

import com.example.atmV1.domain.repositories.BankRepo
import com.example.atmV1.domain.states.AtmStateActions
import com.example.atmV1.domain.states.EjectCardState
import com.example.atmV1.domain.states.EnterAmountState
import com.example.atmV1.domain.states.InsertCardState
import com.example.atmV1.domain.states.ReadyForTransactionState

enum class AtmState {
    READY_FOR_TRANSACTION_STATE { // generates id and returns
        override fun getAction(atm: Atm, bankRepo: BankRepo): AtmStateActions {
            return ReadyForTransactionState(atm, bankRepo)
        }

        override fun getNextState(isFailedTransaction: Boolean): AtmState {
            return if (isFailedTransaction)
                READY_FOR_TRANSACTION_STATE
            else INSERT_CARD_STATE
        }
    },
    INSERT_CARD_STATE { // gets card details and validates
        override fun getAction(atm: Atm, bankRepo: BankRepo): AtmStateActions {
            return InsertCardState(atm, bankRepo)
        }

        override fun getNextState(isFailedTransaction: Boolean): AtmState {
            return if (isFailedTransaction)
                READY_FOR_TRANSACTION_STATE
            else ENTER_AMOUNT_STATE
        }
    },
    ENTER_AMOUNT_STATE { // gets amt details and validates
        override fun getAction(atm: Atm, bankRepo: BankRepo): AtmStateActions {
            return EnterAmountState(atm, bankRepo)
        }

        override fun getNextState(isFailedTransaction: Boolean): AtmState {
            return if (isFailedTransaction)
                ENTER_AMOUNT_STATE
            else EJECT_CARD_STATE
        }
    },
    EJECT_CARD_STATE { // ejects card
        override fun getAction(atm: Atm, bankRepo: BankRepo): AtmStateActions {
            return EjectCardState(atm, bankRepo)
        }

        override fun getNextState(isFailedTransaction: Boolean): AtmState {
            return if (isFailedTransaction)
                EJECT_CARD_STATE
            else READY_FOR_TRANSACTION_STATE
        }
    };

    abstract fun getAction(atm: Atm, bankRepo: BankRepo): AtmStateActions

    abstract fun getNextState(isFailedTransaction: Boolean = false): AtmState
}