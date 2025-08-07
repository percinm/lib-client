package org.example.project.data.models

import kotlinx.datetime.LocalDateTime
import kotlinx.serialization.Serializable


@Serializable
data class Reservation(
    val id: String? = null,
    val kNo: String,
    val isbn: String,
    val reservationTime: LocalDateTime? = null,
    val expireTime: LocalDateTime? = null,
    val status: Status? = null
) {
    @Serializable
    enum class Status {
        Pending, Confirmed, Outdated, Rejected, Completed
    }
}
