package com.tilda.core.data.network


import com.tilda.core.data.BuildKonfig
import io.ktor.client.*
import io.ktor.client.engine.*
import io.ktor.client.plugins.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.logging.*
import io.ktor.client.request.header
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json

object HttpClientFactory {

    fun create(engine: HttpClientEngine): HttpClient {
        return HttpClient(engine) {
            install(Logging) {
                level = if (BuildKonfig.DEBUG_MODE) LogLevel.ALL else LogLevel.NONE
                sanitizeHeader { header -> header.equals("x-api-key", ignoreCase = true) }
                logger = object : Logger {
                    override fun log(message: String) {
                        println(message)
                    }
                }
            }
            install(HttpTimeout) {
                requestTimeoutMillis = 20_000L
                socketTimeoutMillis = 20_000L
            }
            install(ContentNegotiation) {
                json(
                    json = Json { ignoreUnknownKeys = true }
                )
            }
            defaultRequest {
                contentType(type = ContentType.Application.Json)
                if (BuildKonfig.API_KEY.isNotBlank()) {
                    header("x-api-key", BuildKonfig.API_KEY)
                }
            }
        }
    }
}