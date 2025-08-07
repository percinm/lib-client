package org.example.project.data.repositoryImpls

import io.ktor.client.statement.HttpResponse
import org.example.project.data.models.Reservation
import org.example.project.data.models.User
import org.example.project.data.services.ReservationService
import org.example.project.domain.repositories.ReservationRepository

class ReservationRepoImpl(private val service: ReservationService): ReservationRepository {

    override suspend fun getReservations(authUser: User): HttpResponse {
        return service.getReservations(authUser)
    }

    override suspend fun getReservationsByKNo(kNo: String, authUser: User): HttpResponse {
        return service.getReservationsByKNo(kNo, authUser)
    }

    override suspend fun addReservation(reservation: Reservation, authUser: User): HttpResponse {
        return service.addReservation(reservation, authUser)
    }

    override suspend fun updateReservation(reservation: Reservation, id: String, authUser: User): HttpResponse {
        return service.updateReservation(reservation, id, authUser)
    }

    override suspend fun updateWithAuthReservation(reservation: Reservation, authUser: User): HttpResponse {
        return service.updateWithAuthReservation(reservation, authUser)
    }

    override suspend fun deleteReservation(reservation: Reservation, id: String, authUser: User, ): HttpResponse {
        return service.deleteReservation(reservation, id, authUser)
    }
}