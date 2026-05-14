package com.example.atmV1.data

import com.example.atmV1.domain.models.Atm

object AtmData {

    private val atms = hashMapOf<Int, Atm>()

    fun feeder() {
        for (i in 1..100) {
            atms[i] = Atm(1)
        }
    }

    fun get() = atms
}