package com.example.atmV1.domain.repositories

import com.example.atmV1.domain.models.Atm

interface AtmRepo {

    fun getAtmDetails(atmId: Int): Atm

    fun updateAtmDetails(atm: Atm)
}