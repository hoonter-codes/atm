package com.example.atmV1.controller.routing

import com.example.atmV1.controller.EnterAmountController
import com.example.atmV1.controller.EnterCardDetailsController
import com.example.atmV1.controller.InitialiseTransactionController
import com.example.atmV1.data.AtmData
import com.example.atmV1.data.AtmRepoImpl
import com.example.atmV1.data.BankRepoImpl
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.*
import io.ktor.server.routing.*
import io.ktor.server.response.respond

fun Application.configureAtmV1Routing() {

    val atmData = AtmData
    atmData.feeder()
    val atmRepo = AtmRepoImpl(atmData)
    val bankRepo = BankRepoImpl(atmRepo)

    routing {
        get("/") {
            call.respond(HttpStatusCode.OK)
        }

        post("/v1/start") {
            InitialiseTransactionController(atmRepo, bankRepo).invoke(call)
        }
        post("/v1/card/details") {
            EnterCardDetailsController(atmRepo, bankRepo).invoke(call)
        }
        post("/v1/amount") {
            EnterAmountController(atmRepo, bankRepo).invoke(call)
        }
    }
}