package org.example.project.data.services

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import org.example.project.data.LibApi
import org.example.project.data.models.Reservation
import org.example.project.data.models.User

private const val path = "/reservations"

class ReservationService(client: HttpClient): LibApi(client) {

    suspend fun getReservations(authUser: User): HttpResponse {
        return client.get {
            req(path, authUser)
        }
    }

    suspend fun getReservationsByKNo(kNo: String, authUser: User): HttpResponse {
        return client.get {
            req("${path}/$kNo", authUser)
            setBody(kNo)
        }
    }

    suspend fun addReservation(reservation: Reservation, authUser: User): HttpResponse {
        return client.post {
            req(path, authUser)
            setBody(reservation)
        }.body()
    }

    suspend fun updateWithAuthReservation(reservation: Reservation, authUser: User): HttpResponse {
        return client.put {
            req("${path}/auth/${reservation.id}", authUser)
            setBody(reservation)
        }.body()
    }

    suspend fun updateReservation(reservation: Reservation, id: String, authUser: User): HttpResponse {
        return client.put {
            req("${path}/$id", authUser)
            setBody(reservation)
        }.body()
    }

    suspend fun deleteReservation(reservation: Reservation, id: String, authUser: User): HttpResponse {
        return client.delete {
            req("${path}/$id", authUser)
            setBody(reservation)
        }.body()
    }
}