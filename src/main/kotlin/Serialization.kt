package com.example

import io.ktor.server.application.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.serialization.kotlinx.xml.*

fun Application.configureSerialization() {
    install(ContentNegotiation) {
        xml()
    }
}
