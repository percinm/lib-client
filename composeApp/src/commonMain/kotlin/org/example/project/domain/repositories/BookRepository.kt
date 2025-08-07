package org.example.project.domain.repositories

import io.ktor.client.statement.HttpResponse
import org.example.project.data.models.Book
import org.example.project.data.models.BookWithGenres
import org.example.project.data.models.Genre
import org.example.project.data.models.User

interface BookRepository {
    suspend fun getBooks(authUser: User): List<BookWithGenres>
    suspend fun getBook(isbn: String, authUser: User): List<Genre>
    suspend fun addBook(book: Book, genres: List<Genre>, authUser: User): HttpResponse
    suspend fun updateBook(book: Book, isbn: String, genres: List<Genre>, authUser: User): HttpResponse
    suspend fun getBooksByAuthor(author: String, authUser: User): List<BookWithGenres>
}
