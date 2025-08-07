package org.example.project.data.services

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import org.example.project.data.LibApi
import org.example.project.data.models.Log
import org.example.project.data.models.User

private const val path = "/logs"

class LogService(client: HttpClient): LibApi(client) {

    suspend fun getLogs(authUser: User): List<Log> {
        return client.get {
            req(path, authUser)
        }.body()
    }
}