package com.example.atmV1.domain.models

class Atm (
    val id: Int,
    var state: AtmState = AtmState.READY_FOR_TRANSACTION_STATE,
    var transactionDetails: Transaction? = null
)