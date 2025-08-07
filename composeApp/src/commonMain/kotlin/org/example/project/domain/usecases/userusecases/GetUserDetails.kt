package org.example.project.domain.usecases.userusecases

import org.example.project.data.models.User
import org.example.project.domain.repositories.UserRepository
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import kotlin.getValue

class GetUserDetails(private  val userRepository : UserRepository): KoinComponent {

    @Throws(Exception::class)
    suspend operator fun invoke(kNo : String, authUser: User) : User? {
        return userRepository.getUser(kNo, authUser)
    }
}