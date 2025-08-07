package org.example.project.presentation.ui.destinations

import androidx.compose.runtime.Composable
import org.example.project.presentation.viewmodels.AuthVM
import org.example.project.presentation.viewmodels.BookVM
import org.koin.compose.viewmodel.koinViewModel
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.project.data.models.Book
import org.example.project.data.models.Genre
import org.example.project.presentation.ui.components.GenreDropdownMenu

@Composable
fun AddDestination(authVM: AuthVM) {

    val bookVM = koinViewModel<BookVM>()

    val authState = authVM.uiState.collectAsState()
    bookVM.getAllGenres(authState.value.auth!!)
    val genres = bookVM.uiState.collectAsState().value.genres
    var selectedTabIndex by remember { mutableStateOf(0) }

    // Tab Titles
    val tabs = listOf("Book", "Genre")

    Column(
        modifier = Modifier.fillMaxWidth()
        .heightIn(max = 800.dp)
        .verticalScroll(rememberScrollState())
    ) {
        // TabRow for switching between Book and Genre forms
        TabRow(selectedTabIndex = selectedTabIndex) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTabIndex == index,
                    onClick = { selectedTabIndex = index },
                    text = { Text(title) }
                )
            }
        }

        // Show the corresponding form based on the selected tab
        when (selectedTabIndex) {
            0 -> BookDetailsForm(authVM, bookVM, genres)
            1 -> GenreDetailsForm(authVM, bookVM)
        }
    }
}

@Composable
fun BookDetailsForm(authVM: AuthVM, bookVM: BookVM, genres: List<Genre>?) {

    val authUser = authVM.uiState.collectAsState().value.auth
    var isbn by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }
    var author by remember { mutableStateOf("") }
    var publicationYear by remember { mutableStateOf("") }
    var publisher by remember { mutableStateOf("") }
    var pageCount by remember { mutableStateOf("") }
    var column by remember { mutableStateOf("") }
    var row by remember { mutableStateOf("") }
    var selectedGenres by remember { mutableStateOf(emptyList<Genre>()) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        TextField(
            value = isbn,
            onValueChange = { isbn = it },
            label = { Text("ISBN") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        )

        TextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        )

        TextField(
            value = author,
            onValueChange = { author = it },
            label = { Text("Author") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        )

        TextField(
            value = publicationYear,
            onValueChange = { publicationYear = it },
            label = { Text("Year") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        )

        TextField(
            value = publisher,
            onValueChange = { publisher = it },
            label = { Text("Publisher") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        )

        TextField(
            value = pageCount,
            onValueChange = { pageCount = it },
            label = { Text("Page Count") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        )

        TextField(
            value = column,
            onValueChange = { column = it },
            label = { Text("Column") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        )

        TextField(
            value = row,
            onValueChange = { row = it },
            label = { Text("Row") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        )

        GenreDropdownMenu(
            genres = genres!!,
            selectedGenres = selectedGenres,
            onGenreSelected = { genre ->
                selectedGenres = selectedGenres + genre
            },
            onGenreRemoved = { genre ->
                selectedGenres = selectedGenres.filter { it.id != genre.id }
            }
        )

        // Save Button
        Button(
            onClick = {
                val book = Book(
                    isbn = isbn,
                    name = name,
                    author = author,
                    publisher = publisher,
                    publicationYear = publicationYear,
                    pageCount = pageCount,
                    row = row,
                    column = column,
                    isActive = true
                )
                bookVM.addBook(book, selectedGenres, authUser!!)
                isbn = ""
                name = ""
                author = ""
                publisher = ""
                publicationYear = ""
                pageCount = ""
                row = ""
                column = ""
            },
            modifier = Modifier
                .padding(top = 16.dp)
                .fillMaxWidth()
        ) {
            Text("Save Book")
        }
    }
}

@Composable
fun GenreDetailsForm(authVM: AuthVM, bookVM: BookVM) {

    val authUser = authVM.uiState.collectAsState().value.auth
    var genreName by remember { mutableStateOf("") }
    var floor by remember { mutableStateOf("") }
    var bookshelfNumber by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        TextField(
            value = genreName,
            onValueChange = { genreName = it },
            label = { Text("Genre Name") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        )

        TextField(
            value = floor,
            onValueChange = { floor = it },
            label = { Text("Floor") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        )

        TextField(
            value = bookshelfNumber,
            onValueChange = { bookshelfNumber = it },
            label = { Text("Bookshelf Number") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        )

        // Save Button
        Button(
            onClick = {
                val genre = Genre(
                    name = genreName,
                    floor = floor,
                    bookshelfNumber = bookshelfNumber
                )
                bookVM.addGenre(genre, authUser!!)
                genreName = ""
                floor = ""
                bookshelfNumber = ""
            },
            modifier = Modifier
                .padding(top = 16.dp)
                .fillMaxWidth()
        ) {
            Text("Save Genre")
        }
    }
}
