package org.example.project.domain.usecases.reservationusecases

import io.ktor.client.statement.HttpResponse
import org.example.project.data.models.Reservation
import org.example.project.data.models.User
import org.example.project.domain.repositories.ReservationRepository
import org.koin.core.component.KoinComponent

class UpdateReservation(private val reservationRepository: ReservationRepository): KoinComponent {

    @Throws(Exception::class)
    suspend operator fun invoke(reservation: Reservation, id: String, authUser: User) : HttpResponse {
        return reservationRepository.updateReservation(reservation, id, authUser)
    }
}