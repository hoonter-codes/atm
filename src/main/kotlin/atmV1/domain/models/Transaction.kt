package com.example.atmV1.domain.models

data class Transaction (
    val id: String,
    var card: Card? = null,
    var amount: Int? = null
) {
    override fun toString(): String {
        return "id='$id', amount=$amount"
    }
}