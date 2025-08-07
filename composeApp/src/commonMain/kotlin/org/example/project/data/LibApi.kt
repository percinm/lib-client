package org.example.project.data

import io.ktor.client.HttpClient
import io.ktor.client.request.HttpRequestBuilder
import io.ktor.client.request.basicAuth
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.http.encodedPath
import io.ktor.http.headers
import io.ktor.http.takeFrom
import org.example.project.data.models.User

private const val  BASE_URL = "http://127.0.0.1:8081"

abstract class LibApi (protected val client: HttpClient) {

    fun HttpRequestBuilder.req(endpoint: String, authUser: User) {
        url {
            takeFrom(BASE_URL)
            encodedPath += endpoint
        }
        headers {
            basicAuth(authUser.kNo, authUser.password.toString())
        }
        contentType(ContentType.Application.Json)

    }
}