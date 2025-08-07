package org.example.project.domain.usecases.bookusecases

import org.example.project.data.models.BookWithGenres
import org.example.project.data.models.User
import org.example.project.domain.repositories.BookRepository
import org.koin.core.component.KoinComponent

class GetBooks(private val bookRepository: BookRepository): KoinComponent {

    @Throws(Exception::class)
    suspend operator fun invoke(authUser: User) : List<BookWithGenres> {
        return bookRepository.getBooks(authUser)
    }
}