package org.example.project.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.ktor.client.statement.bodyAsText
import io.ktor.http.HttpStatusCode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.project.data.models.Book
import org.example.project.data.models.BookWithGenres
import org.example.project.data.models.Genre
import org.example.project.data.models.User
import org.example.project.domain.usecases.bookusecases.AddBook
import org.example.project.domain.usecases.bookusecases.GetBookDetails
import org.example.project.domain.usecases.bookusecases.GetBooks
import org.example.project.domain.usecases.bookusecases.GetBooksByAuthor
import org.example.project.domain.usecases.bookusecases.UpdateBook
import org.example.project.domain.usecases.genreusecases.AddGenre
import org.example.project.domain.usecases.genreusecases.DeleteGenre
import org.example.project.domain.usecases.genreusecases.GetGenres
import org.example.project.domain.usecases.genreusecases.UpdateGenre

data class BookUIState(
    val book: Book?,
    val status: String?,
    val books: List<BookWithGenres>?,
    val genres: List<Genre>,
    val selectedGenres: List<Genre>,
    val genre: Genre?
)

class BookVM(
    private val createBook: AddBook,
    private val getBooks: GetBooks,
    private val getBookDetails: GetBookDetails,
    private val getBooksByAuthor: GetBooksByAuthor,
    private val updateBook: UpdateBook,
    private val createGenre: AddGenre,
    private val deletegenre: DeleteGenre,
    private val getGenres: GetGenres,
    private val updategenre: UpdateGenre
): ViewModel() {

    private val _uiState = MutableStateFlow(
        BookUIState(
            book = null,
            status = null,
            books = null,
            genres = emptyList(),
            selectedGenres = emptyList(),
            genre = null
        )
    )
    val uiState = _uiState.asStateFlow()

    fun getAllBooks(authUser: User) {
        viewModelScope.launch {
            val data = getBooks(authUser)
            _uiState.update { it.copy(books = data) }
        }
    }

    fun addBook(book: Book, genres: List<Genre>, authUser: User) {
        viewModelScope.launch {
            val resStatus = createBook(book, genres, authUser)
            _uiState.update { it.copy(status = resStatus.bodyAsText())
            }
        }
    }

    fun getDetails(isbn: String, authUser: User) {
        viewModelScope.launch {
            val data = getBookDetails(isbn, authUser)
            _uiState.update { it.copy(selectedGenres = data) }
        }
    }

    fun getByAuthor(author: String, authUser: User) {
        viewModelScope.launch {
            val data = getBooksByAuthor(author, authUser)
            _uiState.update {
                it.copy(books = data)
            }
        }
    }

    fun update(book: Book, isbn: String, genres: List<Genre>, authUser: User) {
        viewModelScope.launch {
            val resStatus = updateBook(
                book = book,
                isbn = isbn,
                genres = genres,
                authUser = authUser
            )
            if (resStatus.status == HttpStatusCode.OK)
                getAllBooks(authUser)
        }
    }

    fun getAllGenres(authUser: User) {
        viewModelScope.launch {
            val data = getGenres(authUser)
            _uiState.update { it.copy(genres = data) }
        }
    }

    fun addGenre(genre: Genre, authUser: User) {
        viewModelScope.launch {
            val resStatus = createGenre(genre, authUser)
            _uiState.update { it.copy(status = resStatus.bodyAsText()) }
        }
    }

    fun deleteGenre(genre: Genre, authUser: User) {
        viewModelScope.launch {
            val resStatus = deletegenre(genre, authUser).bodyAsText()
            _uiState.update {
                it.copy(status = resStatus)
            }
        }
    }

    fun updateGenre(genre: Genre, id: String, authUser: User) {
        viewModelScope.launch {
            val resStatus = updategenre(genre, id, authUser).bodyAsText()
            _uiState.update {
                it.copy(status = resStatus)
            }
        }
    }

    fun logoutBook() {
        _uiState.update {
            it.copy(
                book = null,
                status = null,
                books = null,
                genres = emptyList(),
                selectedGenres = emptyList(),
                genre = null
            )
        }
    }
}