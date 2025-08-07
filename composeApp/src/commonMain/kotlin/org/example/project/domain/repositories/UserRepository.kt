package org.example.project.domain.repositories

import io.ktor.client.statement.HttpResponse
import org.example.project.data.models.User

interface UserRepository {
    suspend fun getUsers(authUser: User): List<User>
    suspend fun getUser(kNo: String, authUser: User): User?
    suspend fun addUser(user: User, authUser: User): HttpResponse
    suspend fun updateUser(user: User, kNo: String, authUser: User): HttpResponse
    suspend fun authUpdate(user: User, kNo: String, authUser: User): HttpResponse
    suspend fun login(user: User, authUser: User): HttpResponse
    suspend fun logout(authUser: User): HttpResponse
}