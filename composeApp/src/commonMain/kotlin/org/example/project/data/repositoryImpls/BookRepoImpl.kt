package org.example.project.data.repositoryImpls

import io.ktor.client.statement.HttpResponse
import org.example.project.data.models.Book
import org.example.project.data.models.BookWithGenres
import org.example.project.data.models.Genre
import org.example.project.data.models.User
import org.example.project.data.services.BookService
import org.example.project.domain.repositories.BookRepository

class BookRepoImpl(private val service: BookService): BookRepository {
    override suspend fun getBooks(authUser: User): List<BookWithGenres> {
        return service.getBooks(authUser)
    }

    override suspend fun getBook(isbn: String, authUser: User): List<Genre> {
        return service.getBook(isbn, authUser)
    }

    override suspend fun addBook(book: Book, genres: List<Genre>, authUser: User): HttpResponse {
        return service.addBook(book, genres, authUser)
    }

    override suspend fun updateBook(book: Book, isbn: String, genres: List<Genre>, authUser: User): HttpResponse {
        return service.updateBook(book,isbn, genres, authUser)
    }

    override suspend fun getBooksByAuthor(author: String, authUser: User): List<BookWithGenres> {
        return service.getBooksByAuthor(author, authUser)
    }
}