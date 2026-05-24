package com.faizulla

import at.favre.lib.crypto.bcrypt.BCrypt
import com.faizulla.database.DatabaseFactory
import com.faizulla.database.UsersTable
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.*
import io.ktor.server.request.receive
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.transactions.transaction

fun Application.configureRouting() {
    routing {
        get("/") {
            call.respondText("Hello, World!")
        }
        post("/signup") {
            val request = call.receive<SignupRequest>()
            val hashedPassword = BCrypt
                .withDefaults()
                .hashToString(12, request.password.toCharArray())
            transaction {
                UsersTable.insert {
                    it[userName] = request.userName
                    it[email] = request.email
                    it[password] = hashedPassword
                }
            }
            call.respond(
                HttpStatusCode.OK, "User Created"
            )
        }
    }
}
