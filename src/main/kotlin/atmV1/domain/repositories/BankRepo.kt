package com.example.atmV1.domain.repositories

import com.example.atmV1.domain.models.Atm
import com.example.atmV1.domain.models.Card

interface BankRepo {

    fun createTransaction(atmId: Int): Atm

    fun cancelTransaction(atmId: Int): Atm

    fun updateAndValidateCardDetails(atmId: Int, card: Card): Atm

    fun updateAmount(atmId: Int, amount: Int): Atm

    fun resetTransactionDetails(atmId: Int): Atm
}