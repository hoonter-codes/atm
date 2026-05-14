package com.example

import com.example.atmV1.controller.routing.configureAtmV1Routing
import io.ktor.server.application.Application

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.module() {
    configureSerialization()
    configureAtmV1Routing()
}
