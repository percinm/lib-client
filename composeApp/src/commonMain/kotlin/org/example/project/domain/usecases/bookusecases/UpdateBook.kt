package org.example.project.domain.usecases.bookusecases

import io.ktor.client.statement.HttpResponse
import org.example.project.data.models.Book
import org.example.project.data.models.Genre
import org.example.project.data.models.User
import org.example.project.domain.repositories.BookRepository
import org.koin.core.component.KoinComponent

class UpdateBook(private val bookRepository: BookRepository): KoinComponent {

    @Throws(Exception::class)
    suspend operator fun invoke(book: Book, isbn: String, genres: List<Genre>, authUser: User) : HttpResponse {
        return bookRepository.updateBook(book, isbn, genres, authUser)
    }
}