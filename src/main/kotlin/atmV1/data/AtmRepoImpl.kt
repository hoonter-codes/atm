package com.example.atmV1.data

import com.example.atmV1.domain.models.Atm
import com.example.atmV1.domain.repositories.AtmRepo

class AtmRepoImpl(
    atmData: AtmData
) : AtmRepo {

    private val atms = atmData.get()

    override fun getAtmDetails(atmId: Int): Atm {
        return atms[atmId]!!
    }

    override fun updateAtmDetails(atm: Atm) {
        atms[atm.id] = atm
    }
}