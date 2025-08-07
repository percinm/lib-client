package org.example.project.presentation.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.unit.dp
import org.example.project.data.models.Book
import org.example.project.data.models.Genre
import org.example.project.data.models.Reservation
import org.example.project.data.models.User
import org.example.project.domain.rules.isValidISBN
import org.example.project.presentation.viewmodels.AuthVM
import org.example.project.presentation.viewmodels.BookVM
import org.example.project.presentation.viewmodels.ReservationVM
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun BookDetailsCard(authVM: AuthVM, book: Book, bookVM: BookVM, genres: List<Genre>, bookGenres: List<Genre>, isReserve: Boolean) {

    val reservationVM = koinViewModel<ReservationVM>()
    val authUser = authVM.uiState.collectAsState().value.auth!!

    val isEditable = (authUser.role != User.UserRole.VISITOR)
    var selectedGenres by remember { mutableStateOf(bookGenres) }
    var isbn by remember { mutableStateOf(book.isbn) }
    var name by remember { mutableStateOf(book.name) }
    var author by remember { mutableStateOf(book.author) }
    var publicationYear by remember { mutableStateOf(book.publicationYear) }
    var publisher by remember { mutableStateOf(book.publisher) }
    var pageCount by remember { mutableStateOf(book.pageCount) }
    var column by remember { mutableStateOf(book.column) }
    var row by remember { mutableStateOf(book.row) }
    var isActive by remember { mutableStateOf(book.isActive) }
    var isCanReserve by remember { mutableStateOf(!isReserve) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        TextField(
            value = isbn,
            onValueChange = { isbn = it },
            label = { Text("ISBN") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            readOnly = !isEditable
        )

        TextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            readOnly = !isEditable
        )

        TextField(
            value = author,
            onValueChange = { author = it },
            label = { Text("Author") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            readOnly = !isEditable
        )

        TextField(
            value = publicationYear,
            onValueChange = {
                if (it.length <= 4 && it.all { char -> char.isDigit() })
                    publicationYear = it
            },
            label = { Text("Year") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            readOnly = !isEditable
        )

        TextField(
            value = publisher,
            onValueChange = { publisher = it },
            label = { Text("Publisher") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            readOnly = !isEditable
        )

        if (!isEditable) {
            LazyColumn(
                modifier = Modifier.heightIn(max = 200.dp)
            ) {
                items(count = selectedGenres.size) { index ->
                    val genre = selectedGenres[index]
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = genre.name, modifier = Modifier.weight(1f))
                    }
                }
            }
        }

        if (!isEditable && isActive) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Button(
                    enabled = isCanReserve,
                    onClick = {
                        val reservation = Reservation(
                            isbn = isbn,
                            kNo = authUser.kNo
                    )
                        reservationVM.add(reservation, authUser)
                        isCanReserve = !isCanReserve
                    },
                    modifier = Modifier
                        .padding(top = 16.dp)
                        .fillMaxWidth()
                ) {
                    Text(text = "Reservation", style = MaterialTheme.typography.bodyLarge)
                }
            }
        }

        if (isEditable) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "Is Active:", style = MaterialTheme.typography.bodyLarge)
                Checkbox(
                    checked = isActive,
                    onCheckedChange = { isChecked -> isActive = isChecked }
                )
            }
        }

        if (isEditable) {
            GenreDropdownMenu(
                genres = genres,
                selectedGenres = selectedGenres,
                onGenreSelected = { genre ->
                    selectedGenres = selectedGenres + genre
                },
                onGenreRemoved = { genre ->
                    selectedGenres = selectedGenres.filter { it.id != genre.id }
                }
            )
        }

        if (isEditable) {
            Button(
                enabled = isValidISBN(isbn),
                onClick = { val updatedBook = Book(
                    isbn = isbn,
                    name = name,
                    author = author,
                    publisher = publisher,
                    publicationYear = publicationYear,
                    pageCount = pageCount,
                    row = row,
                    column = column,
                    isActive = isActive
                )
                    bookVM.update(updatedBook, book.isbn, selectedGenres, authUser)
                          },
                modifier = Modifier
                    .padding(top = 16.dp)
                    .fillMaxWidth()
            ) {
                if (!isValidISBN(isbn))
                    Text(text = "Must be valid ISBN")
                else
                    Text(text = "Save")
            }
        }
    }
}

@Composable
fun GenreDropdownMenu(
    genres: List<Genre>,
    selectedGenres: List<Genre>,
    onGenreSelected: (Genre) -> Unit,
    onGenreRemoved: (Genre) -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }

    Text(
        text = "Select Genres",
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded }
            .padding(8.dp),
        style = MaterialTheme.typography.bodyLarge.copy(color = MaterialTheme.colorScheme.primary)
    )

    LazyColumn(
        modifier = Modifier
            .heightIn(max = 200.dp)
            .padding(8.dp)
            .background(MaterialTheme.colorScheme.background, shape = MaterialTheme.shapes.medium)
    ) {
        items(count = selectedGenres.size) { index ->
            val genre = selectedGenres[index]
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = genre.name,
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.bodyLarge
                )
                IconButton(onClick = { onGenreRemoved(genre) }) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Remove genre",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }

    AnimatedVisibility(
        visible = expanded,
        enter = fadeIn(),
        exit = fadeOut(),
        modifier = Modifier.shadow(8.dp, MaterialTheme.shapes.medium) // Gölge ekleme
    ) {
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier
                .background(MaterialTheme.colorScheme.surface, shape = MaterialTheme.shapes.medium)
                .shadow(4.dp) // Gölge
                .padding(8.dp)
        ) {
            genres.forEach { genre ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = genre.name,
                            style = MaterialTheme.typography.bodyLarge.copy(
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        )
                    },
                    onClick = {
                        if (genre !in selectedGenres) {
                            onGenreSelected(genre)
                        }
                        expanded = false
                    },
                    modifier = Modifier
                        .padding(8.dp)
                        .fillMaxWidth()
                )
            }
        }
    }
}