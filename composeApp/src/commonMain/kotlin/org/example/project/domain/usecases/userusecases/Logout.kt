package org.example.project.domain.usecases.userusecases

import io.ktor.client.statement.HttpResponse
import org.example.project.data.models.User
import org.example.project.domain.repositories.UserRepository
import org.koin.core.component.KoinComponent

class Logout(private val userRepository: UserRepository): KoinComponent {

    @Throws(Exception::class)
    suspend operator fun invoke(authUser: User): HttpResponse {
        return userRepository.logout(authUser)
    }
}