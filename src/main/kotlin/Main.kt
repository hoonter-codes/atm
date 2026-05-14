package com.example

import com.example.atmV1.controller.routing.configureAtmV1Routing
import io.ktor.server.application.Application
import io.ktor.server.netty.EngineMain

fun main(args: Array<String>) {
    EngineMain.main(args)
}

fun Application.module() {
    configureSerialization()
    configureAtmV1Routing()
}
