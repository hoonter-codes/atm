package com.example.atmV1.data

import com.example.atmV1.domain.models.Atm
import com.example.atmV1.domain.models.Card
import com.example.atmV1.domain.models.Transaction
import com.example.atmV1.domain.repositories.AtmRepo
import com.example.atmV1.domain.repositories.BankRepo

class BankRepoImpl(
    private val atmRepo: AtmRepo
) : BankRepo {

    override fun createTransaction(atmId: Int): Atm {
        atmRepo.getAtmDetails(atmId).let { atmDetail ->
            atmDetail.transactionDetails = Transaction(id = System.currentTimeMillis().toString())
            atmDetail.state = atmDetail.state.getNextState()
            atmRepo.updateAtmDetails(atmDetail)
            return atmDetail
        }
    }

    override fun cancelTransaction(atmId: Int): Atm {
        atmRepo.getAtmDetails(atmId).let { atmDetail ->
            atmDetail.state = atmDetail.state.getNextState()
            atmDetail.transactionDetails = null
            atmRepo.updateAtmDetails(atmDetail)
            return atmDetail
        }
    }

    override fun updateAndValidateCardDetails(
        atmId: Int,
        card: Card
    ): Atm {
        atmRepo.getAtmDetails(atmId).let { atmDetail ->
            if (validateCardDetails(card)) {
                atmDetail.state = atmDetail.state.getNextState()
                atmDetail.transactionDetails!!.card = card
                atmRepo.updateAtmDetails(atmDetail)
                return atmDetail
            } else {
                cancelTransaction(atmId)
                return atmDetail
            }
        }
    }

    override fun updateAmount(atmId: Int, amount: Int): Atm {
        atmRepo.getAtmDetails(atmId).let { atmDetail ->
            if (validateAmount(amount)) {
                atmDetail.state = atmDetail.state.getNextState()
                atmDetail.transactionDetails!!.amount = amount
                atmRepo.updateAtmDetails(atmDetail)
            }
            return atmDetail
        }
    }

    override fun resetTransactionDetails(atmId: Int): Atm {
        atmRepo.getAtmDetails(atmId).let { atmDetail ->
            atmDetail.state = atmDetail.state.getNextState()
            atmDetail.transactionDetails = null
            return atmDetail
        }
    }

    private fun validateCardDetails(card: Card): Boolean = true

    private fun validateAmount(amount: Int): Boolean = true
}