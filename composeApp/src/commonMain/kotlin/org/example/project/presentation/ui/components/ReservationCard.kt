package org.example.project.presentation.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import createNotification
import kotlinx.datetime.*
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.format
import kotlinx.datetime.format.char
import kotlinx.datetime.toLocalDateTime
import org.example.project.data.models.Reservation
import org.example.project.data.models.Reservation.Status
import org.example.project.data.models.User
import org.example.project.presentation.viewmodels.AuthVM
import org.example.project.presentation.viewmodels.ReservationVM

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReservationCard(reservation: Reservation, reservationVM: ReservationVM, authVM: AuthVM, bookName: String) {

    val authUser = authVM.uiState.collectAsState().value.auth!!

    var allowedStatuses = emptyList<Status>()
    var selectedStatus by remember { mutableStateOf(reservation.status) }
    if (reservation.status == Status.Pending)
        allowedStatuses = listOf(Status.Confirmed, Status.Rejected)
    else if (reservation.status == Status.Confirmed || reservation.status == Status.Outdated)
        allowedStatuses = listOf(Status.Completed)

    if (authUser.role == User.UserRole.VISITOR) {
        val dayNotification = createNotification(NotificationType.TOAST)
        val weekNotification = createNotification(NotificationType.TOAST)
        val dayTime = Clock.System.now().plus(1, DateTimeUnit.DAY, TimeZone.currentSystemDefault())
            .toLocalDateTime(TimeZone.currentSystemDefault())
        val weekTime = Clock.System.now().plus(7, DateTimeUnit.DAY, TimeZone.currentSystemDefault())
            .toLocalDateTime(TimeZone.currentSystemDefault())
        if (reservation.expireTime!! < dayTime)
            dayNotification.show("$bookName adlı kitabın iade tarihi yaklaştı!")
        else if (reservation.expireTime < weekTime)
            weekNotification.show("$bookName adlı kitabın iade tarihi geldi!")
    }

    val cardBackgroundColor = when (reservation.status) {
        Status.Outdated -> Color(0xFFF44336) // Red: Eski, geçersiz durumlar için
        Status.Confirmed -> Color(0xFF4CAF50) // Green: Onaylanmış durumlar için
        Status.Pending -> Color(0xFFFFC107) // Yellow: Bekleyen işlemler için
        Status.Rejected -> Color(0xFF9E9E9E) // Grey: Reddedilmiş işlemler için
        Status.Completed -> Color(0xFF2196F3) // Blue: Tamamlanmış işlemler için
        null -> Color.Transparent // Varsayılan durum
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.elevatedCardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = cardBackgroundColor)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = bookName, style = MaterialTheme.typography.headlineMedium)
            Text(text = reservation.kNo, style = MaterialTheme.typography.titleMedium)
            Text(text = reservation.reservationTime!!.format(LocalDateTime.Format {
                dayOfMonth(); char('.'); monthNumber(); char('.'); year()
            }), style = MaterialTheme.typography.titleMedium)
            Text(text = reservation.expireTime!!.format(LocalDateTime.Format {
                dayOfMonth(); char('.'); monthNumber(); char('.'); year()
            }), style = MaterialTheme.typography.titleMedium)
        }

        if (authUser.role != User.UserRole.VISITOR && allowedStatuses.isNotEmpty()) {
            var expanded by remember { mutableStateOf(false) }

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                Text(
                    text = selectedStatus?.name!!,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .clickable { expanded = !expanded }
                        .menuAnchor(MenuAnchorType.PrimaryEditable)
                )

                ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {

                    allowedStatuses.forEach { status ->
                        DropdownMenuItem(
                            text = { Text(status.name) },
                            onClick = {
                                selectedStatus = status
                                expanded = false
                            }
                        )
                    }
                }
            }

            if (allowedStatuses.isNotEmpty()) {
                Button(
                    onClick = {
                        val reserv = reservation.copy(status = selectedStatus)
                        reservationVM.updateWithAuth(reserv, authUser)
                    },
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth()
                        .align(Alignment.End)
                ) {
                    Text("Update")
                }
            }
        } else
            Text(reservation.status.toString(), modifier = Modifier.padding(16.dp))

        if (reservation.status == Status.Pending && authUser.role == User.UserRole.VISITOR) {
            Button(
                onClick = { reservationVM.delete(reservation, authUser) },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF44336)),
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()
                    .align(Alignment.End)
            ) {
                Text("Delete")
            }
        }
    }
}
