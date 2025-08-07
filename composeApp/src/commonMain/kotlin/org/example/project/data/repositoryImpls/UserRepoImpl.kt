package org.example.project.data.repositoryImpls

import io.ktor.client.statement.HttpResponse
import org.example.project.data.models.User
import org.example.project.data.services.UserService
import org.example.project.domain.repositories.UserRepository

class UserRepoImpl(private val service : UserService): UserRepository {
    override suspend fun getUsers(authUser: User): List<User> {
        return service.getUsers(authUser)
    }

    override suspend fun getUser(kNo: String, authUser: User): User? {
        return service.getUser(kNo, authUser)
    }

    override suspend fun addUser(user: User, authUser: User): HttpResponse {
        return service.addUser(user, authUser)
    }

    override suspend fun updateUser(user: User, kNo: String, authUser: User): HttpResponse {
        return service.updateUser(user, kNo, authUser)
    }

    override suspend fun authUpdate(user: User, kNo: String, authUser: User): HttpResponse {
        return service.authUpdate(user, kNo, authUser)
    }

    override suspend fun login(user: User, authUser: User): HttpResponse {
        return service.login(user, authUser)
    }

    override suspend fun logout(authUser: User): HttpResponse {
        return service.logout(authUser)
    }
}