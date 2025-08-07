package org.example.project.domain.usecases.bookusecases

import org.example.project.data.models.Genre
import org.example.project.data.models.User
import org.example.project.domain.repositories.BookRepository
import org.koin.core.component.KoinComponent

class GetBookDetails(private val bookRepository: BookRepository): KoinComponent {

    @Throws(Exception::class)
    suspend operator fun invoke(isbn: String, authUser: User) : List<Genre> {
        return bookRepository.getBook(isbn, authUser)
    }
}