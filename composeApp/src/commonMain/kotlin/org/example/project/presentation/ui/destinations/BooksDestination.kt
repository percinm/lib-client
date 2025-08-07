package org.example.project.presentation.ui.destinations

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.example.project.data.models.User
import org.example.project.presentation.ui.components.BookCard
import org.example.project.presentation.viewmodels.AuthVM
import org.example.project.presentation.viewmodels.BookVM
import org.example.project.presentation.viewmodels.ReservationVM
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun BooksDestination(authVM: AuthVM) {

    val authUser = authVM.uiState.collectAsState().value.auth!!
    val reservationVM = koinViewModel<ReservationVM>()
    val bookVM = koinViewModel<BookVM>()
    val bookState = bookVM.uiState.collectAsState().value
    bookVM.getAllBooks(authUser)
    bookVM.getAllGenres(authUser)
    val genres = bookState.genres

    val reservationState = reservationVM.uiState.collectAsState().value.reservations

    if (authUser.role == User.UserRole.VISITOR)
        reservationVM.getByUser(authUser, authUser)
    else
        reservationVM.get(authUser)

    var searchText by remember { mutableStateOf("") }
    var searchParam by remember { mutableStateOf("By Name") }

    var expanded by remember { mutableStateOf(false) }

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                // Dropdown button for search criteria
                TextField(
                    value = searchText,
                    onValueChange = { searchText = it },
                    label = { Text("Search") },
                    modifier = Modifier.weight(1f) // Take remaining space
                )

                Spacer(modifier = Modifier.width(8.dp))

                // Dropdown button
                Box {
                    Text(
                        text = searchParam.replaceFirstChar { it.titlecase() },
                        modifier = Modifier
                            .width(100.dp)
                            .clickable { expanded = !expanded }
                            .background(MaterialTheme.colorScheme.primary, shape = RoundedCornerShape(24.dp))
                            .border(1.dp, MaterialTheme.colorScheme.primary, shape = RoundedCornerShape(24.dp))
                            .padding(8.dp),
                        color = Color.White
                    )
                    DropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false },
                        modifier = Modifier
                            .background(MaterialTheme.colorScheme.surface, shape = MaterialTheme.shapes.medium)
                            .shadow(4.dp)
                            .padding(8.dp)
                    ) {
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = "By Name",
                                    style = MaterialTheme.typography.bodyLarge.copy(
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                )
                            },
                            onClick = {
                                searchParam = "By Name"
                                expanded = false
                            },
                            modifier = Modifier
                                .padding(8.dp)
                                .fillMaxWidth()
                        )
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = "By Author",
                                    style = MaterialTheme.typography.bodyLarge.copy(
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                )
                            },
                            onClick = {
                                searchParam = "By Author"
                                expanded = false
                            },
                            modifier = Modifier
                                .padding(8.dp)
                                .fillMaxWidth()
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (bookState.books.isNullOrEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    BasicText("No books found", modifier = Modifier.padding(16.dp))
                }
            } else {

                val filteredList = if (searchText.isEmpty())
                    bookState.books
                else
                    bookState.books.filter {
                        when (searchParam) {
                            "By Author" -> it.book.author.contains(searchText, ignoreCase = true)
                            else -> it.book.name.contains(searchText, ignoreCase = true)
                        }
                    }

                val sortedBooks = filteredList.sortedByDescending { it.book.isActive }

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    itemsIndexed(sortedBooks) { index, book ->
                        BookCard(
                            book = book.book,
                            authVM = authVM,
                            bookVM = bookVM,
                            genres = genres,
                            bookGenres = book.genres,
                            isReserve = reservationState!!.any { it.isbn == book.book.isbn }
                        )
                    }
                }
            }
        }
    }
}
