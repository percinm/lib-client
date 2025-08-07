package org.example.project.data.services

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import org.example.project.data.LibApi
import org.example.project.data.models.User

private const val path = "/users"

class UserService(client: HttpClient): LibApi(client) {

    suspend fun getUsers(authUser: User): List<User> {
        return client.get {
            req(path, authUser)
        }.body()
    }

    suspend fun getUser(kNo: String, authUser: User): User? {
        return client.get {
            req("$path/$kNo", authUser)
            setBody(kNo)
        }.body()
    }

    suspend fun addUser(user: User, authUser: User): HttpResponse {
        return client.post {
            req(path, authUser)
            setBody(user)
        }.body()
    }

    suspend fun updateUser(user: User, kNo: String, authUser: User): HttpResponse {
        return client.put {
            req("$path/$kNo", authUser)
            setBody(user)
        }.body()
    }

    suspend fun authUpdate(user: User, kNo: String, authUser: User): HttpResponse {
        return client.put {
            req("$path/auth/$kNo", authUser)
            setBody(user)
        }.body()
    }

    suspend fun login(user: User, authUser: User): HttpResponse {
        return client.post {
            req("$path/login", authUser)
            setBody(user)
        }.body()
    }

    suspend fun logout(authUser: User): HttpResponse {
        return client.get {
            req("$path/logout", authUser)
        }.body()
    }
}