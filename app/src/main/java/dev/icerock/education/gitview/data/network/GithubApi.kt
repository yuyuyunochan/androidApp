package dev.icerock.education.gitview.data.network

import dev.icerock.education.gitview.data.storage.KeyValueStorage
import io.ktor.client.HttpClient
import io.ktor.client.engine.android.Android
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.header
import io.ktor.http.HttpHeaders
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

fun createHttpClient(storage: KeyValueStorage): HttpClient {
    return HttpClient(Android) {

        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
            })
        }

        install(Logging) {
            level = LogLevel.BODY
        }

        defaultRequest {
            url("https://api.github.com/")

            val token = storage.authToken
            if (!token.isNullOrBlank()) {
                header(HttpHeaders.Authorization, "Bearer $token")
            }

            header(HttpHeaders.Accept, "application/vnd.github.v3+json")
        }
    }
}