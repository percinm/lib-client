package org.example.project.data.services

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import org.example.project.data.LibApi
import org.example.project.data.models.Book
import org.example.project.data.models.BookWithGenres
import org.example.project.data.models.Genre
import org.example.project.data.models.User

private const val path = "/books"

class BookService(client: HttpClient): LibApi(client) {

    suspend fun getBooks(authUser: User): List<BookWithGenres> {
        return client.get {
            req(path, authUser)
        }.body()
    }

    suspend fun getBook(isbn: String, authUser: User): List<Genre> {
        return client.get {
            req("$path/$isbn", authUser)
            setBody(isbn)
        }.body()
    }

    suspend fun addBook(book: Book, genres: List<Genre>, authUser: User): HttpResponse {
        return client.post {
            req(path, authUser)
            setBody(BookWithGenres(book, genres))
        }.body()
    }

    suspend fun updateBook(book: Book, isbn: String, genres: List<Genre>, authUser: User): HttpResponse {
        return client.put {
            req("$path/$isbn", authUser)
            setBody(BookWithGenres(book,genres))
        }.body()
    }

    suspend fun getBooksByAuthor(author: String, authUser: User): List<BookWithGenres> {
        return client.get {
            req("$path/$author", authUser)
            setBody(author)
        }.body()
    }
}