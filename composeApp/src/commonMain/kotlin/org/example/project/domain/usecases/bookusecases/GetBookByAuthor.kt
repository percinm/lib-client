package org.example.project.domain.usecases.bookusecases

import org.example.project.data.models.BookWithGenres
import org.example.project.data.models.User
import org.example.project.domain.repositories.BookRepository
import org.koin.core.component.KoinComponent

class GetBooksByAuthor(private val bookRepository: BookRepository): KoinComponent {

    @Throws(Exception::class)
    suspend operator fun invoke(author: String, authUser: User) : List<BookWithGenres> {
        return bookRepository.getBooksByAuthor(author, authUser)
    }
}