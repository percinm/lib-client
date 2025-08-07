package org.example.project.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.ktor.client.call.body
import io.ktor.client.statement.bodyAsText
import io.ktor.http.HttpStatusCode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.project.data.models.Reservation
import org.example.project.data.models.User
import org.example.project.domain.usecases.reservationusecases.AddReservation
import org.example.project.domain.usecases.reservationusecases.DeleteReservation
import org.example.project.domain.usecases.reservationusecases.GetReservation
import org.example.project.domain.usecases.reservationusecases.GetReservationsByKNo
import org.example.project.domain.usecases.reservationusecases.UpdateReservation
import org.example.project.domain.usecases.reservationusecases.UpdateWithAuthReservation

data class ReservationUIState(
    val reservation: Reservation?,
    val status: String?,
    val statusCode: HttpStatusCode?,
    val reservations: List<Reservation>?,
    val userKNo: String?,
)

class ReservationVM(
    private val addReservation: AddReservation,
    private val getReservation: GetReservation,
    private val getReservationsByKNo: GetReservationsByKNo,
    private val updateReservation: UpdateReservation,
    private val deleteReservation: DeleteReservation,
    private val updateWithAuthReservation: UpdateWithAuthReservation
): ViewModel() {

    private val _uiState = MutableStateFlow(
        ReservationUIState(
            status = null,
            reservation = null,
            reservations = emptyList(),
            userKNo = null,
            statusCode = null
        )
    )
    val uiState = _uiState.asStateFlow()

    fun get(authUser: User) {
        viewModelScope.launch {
            val resStatus = getReservation(authUser)
            if (resStatus.status == HttpStatusCode.OK) {
                val reservations: List<Reservation>? = resStatus.body()
                _uiState.update { it.copy(reservations = reservations) }
            }
        }
    }

    fun getByUser(user: User, authUser: User) {
        viewModelScope.launch {
            val resStatus = getReservationsByKNo(user.kNo, authUser)
            if (resStatus.status == HttpStatusCode.OK) {
                val reservations: List<Reservation>? = resStatus.body()
                _uiState.update {
                    it.copy(reservations = reservations)
                }
            }
        }
    }

    fun add(reservation: Reservation, authUser: User) {
        viewModelScope.launch {
            val data = addReservation(reservation, authUser)
            _uiState.update { it.copy(status = data.bodyAsText(), statusCode = data.status) }
        }
    }

    fun update(reservation: Reservation, authUser: User) {
        viewModelScope.launch {
            val data = updateReservation(reservation, reservation.id!!, authUser)
            _uiState.update {
                it.copy(status = data.bodyAsText())
            }
            if (data.status == HttpStatusCode.OK)
                getByUser(authUser, authUser)
        }
    }

    fun delete(reservation: Reservation, authUser: User) {
        viewModelScope.launch {
            val data = deleteReservation(reservation, reservation.id!!, authUser)
            _uiState.update {
                it.copy(status = data.bodyAsText())
            }
            if (data.status == HttpStatusCode.OK)
                getByUser(authUser, authUser)
        }
    }

    fun updateWithAuth(reservation: Reservation, authUser: User) {
        viewModelScope.launch {
            val data = updateWithAuthReservation(reservation, authUser)
            _uiState.update {
                it.copy(status = data.bodyAsText())
            }
            if (data.status == HttpStatusCode.OK)
                get(authUser)
        }
    }

    fun logoutRes() {
        _uiState.update {
            it.copy(
                status = null,
                reservation = null,
                reservations = emptyList(),
                userKNo = null
            )
        }
    }
}