package org.example.project.domain.repositories

import org.example.project.data.models.Log
import org.example.project.data.models.User

interface LogRepository {
    suspend fun getLogs(authUser: User): List<Log>
}