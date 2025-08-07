package org.example.project.data.repositoryImpls

import org.example.project.data.models.Log
import org.example.project.data.models.User
import org.example.project.data.services.LogService
import org.example.project.domain.repositories.LogRepository

class LogRepoImpl(private val service : LogService): LogRepository {

    override suspend fun getLogs(authUser: User): List<Log> {
        return service.getLogs(authUser)
    }
}