package org.example.project.domain.usecases.logusecase

import org.example.project.data.models.Log
import org.example.project.data.models.User
import org.example.project.domain.repositories.LogRepository
import org.koin.core.component.KoinComponent

class GetLogs(private val logRepository: LogRepository): KoinComponent {

    @Throws(Exception::class)
    suspend operator fun invoke(authUser: User) : List<Log> {
        return logRepository.getLogs(authUser)
    }
}