package org.example.project.domain.repositories

import io.ktor.client.statement.HttpResponse
import org.example.project.data.models.Reservation
import org.example.project.data.models.User

interface ReservationRepository {
    suspend fun getReservations(authUser: User): HttpResponse
    suspend fun getReservationsByKNo(kNo: String, authUser: User): HttpResponse
    suspend fun addReservation(reservation: Reservation, authUser: User): HttpResponse
    suspend fun updateReservation(reservation: Reservation, id: String, authUser: User): HttpResponse
    suspend fun updateWithAuthReservation(reservation: Reservation, authUser: User): HttpResponse
    suspend fun deleteReservation(reservation: Reservation, id: String, authUser: User): HttpResponse
}