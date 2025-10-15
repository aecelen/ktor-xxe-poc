package com.example

import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.serialization.Serializable
import nl.adaptivity.xmlutil.serialization.XmlElement

@Serializable
data class StudentData(
    @XmlElement(true)
    val name: String = ""
)

fun Application.configureRouting() {
    routing {
        post("/student") {
            try {
                val studentData = call.receive<StudentData>()
                call.respondText("Received student name is ${studentData.name}.")
            } catch (e: Exception) {
                e.printStackTrace()
                call.respondText("Error: ${e.message}")
            }
        }
    }
}