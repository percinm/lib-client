package org.example.project.data.models

import kotlinx.datetime.LocalDateTime
import kotlinx.serialization.Serializable

@Serializable
data class Log(
    val path: String,
    val method: String,
    val timestamp: LocalDateTime,
    val logLevel: String,
    val userKNo: String? = null,
    val status: String
)
