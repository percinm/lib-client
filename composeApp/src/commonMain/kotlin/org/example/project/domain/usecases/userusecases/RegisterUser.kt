package org.example.project.domain.usecases.userusecases

import io.ktor.client.statement.HttpResponse
import org.example.project.data.models.User
import org.example.project.domain.repositories.UserRepository
import org.koin.core.component.KoinComponent

class RegisterUser(private val userRepository: UserRepository): KoinComponent {

    @Throws(Exception::class)
    suspend operator fun invoke(user: User, authUser: User): HttpResponse {
        return userRepository.addUser(user, authUser)
    }
}