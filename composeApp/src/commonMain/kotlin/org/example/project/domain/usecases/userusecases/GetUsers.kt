package org.example.project.domain.usecases.userusecases

import org.example.project.data.models.User
import org.example.project.domain.repositories.UserRepository
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import kotlin.getValue

class GetUsers(private  val userRepository : UserRepository): KoinComponent {

    @Throws(Exception::class)
    suspend operator fun invoke(authUser: User) : List<User> {
        return userRepository.getUsers(authUser)
    }
}