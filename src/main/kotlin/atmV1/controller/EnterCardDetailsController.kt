package com.example.atmV1.controller

import com.example.atmV1.domain.models.Card
import com.example.atmV1.domain.repositories.AtmRepo
import com.example.atmV1.domain.repositories.BankRepo
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*

class EnterCardDetailsController(
    val atmRepo: AtmRepo,
    val bankRepo: BankRepo
) {

    suspend fun invoke(call: ApplicationCall) {
        try {
            call.parameters["atmId"]!!.toInt().let { atmId ->
                atmRepo.getAtmDetails(atmId).let { atm  ->
                    atm.state.getAction(atm, bankRepo).let { stateActions ->
                        if (!call.parameters["cancel"].isNullOrEmpty() && call.parameters["cancel"]!!.toBoolean())
                            stateActions.cancelTransaction()
                        else call.receive<Card>().let { card ->
                            stateActions.insertCardDetails(card)
                        }
                        call.respond(HttpStatusCode.OK)
                    }
                }
            }
        } catch (e: IllegalStateException) {
            call.respond(HttpStatusCode.BadRequest, e.message ?: "")
        }
    }
}