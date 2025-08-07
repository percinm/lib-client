package org.example.project.presentation.ui.destinations

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.text.BasicText
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.project.data.models.Reservation.Status
import org.example.project.data.models.User
import org.example.project.presentation.ui.components.ReservationCard
import org.example.project.presentation.viewmodels.AuthVM
import org.example.project.presentation.viewmodels.BookVM
import org.example.project.presentation.viewmodels.ReservationVM
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ReservationsDestination(authVM: AuthVM) {

    val bookVM = koinViewModel<BookVM>()
    val authUser = authVM.uiState.collectAsState().value.auth!!
    val reservationVM = koinViewModel<ReservationVM>()
    val reservationState = reservationVM.uiState.collectAsState().value
    val books = bookVM.uiState.collectAsState().value.books!!

    if (authUser.role == User.UserRole.VISITOR)
        reservationVM.getByUser(authUser, authUser)
    else
        reservationVM.get(authUser)

    val reservations = reservationState.reservations!!
    var searchText by remember { mutableStateOf("") }

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            if (authUser.role != User.UserRole.VISITOR) {

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    TextField(
                        value = searchText,
                        onValueChange = { searchText = it },
                        label = { Text("Search With ID") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (reservations.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    BasicText("No reservation found", modifier = Modifier.padding(16.dp))
                }
            } else {

                val filteredList = if (searchText.isEmpty())
                    reservations
                else
                    reservations.filter { it.kNo.contains(searchText, ignoreCase = true) }

                val sortedReservations = filteredList.sortedByDescending {
                    when (it.status!!) {
                        Status.Outdated -> 4
                        Status.Confirmed -> 3
                        Status.Pending -> 2
                        Status.Rejected -> 1
                        Status.Completed -> 0
                    }
                }

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    itemsIndexed(sortedReservations) { index, reservation ->
                        ReservationCard(
                            reservation = reservation,
                            reservationVM = reservationVM,
                            authVM = authVM,
                            bookName = books.find { it.book.isbn == reservation.isbn }?.book?.name!!
                        )
                    }
                }
            }
        }
    }
}