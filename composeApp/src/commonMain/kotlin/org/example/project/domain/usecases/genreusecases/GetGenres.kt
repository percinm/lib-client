package org.example.project.domain.usecases.genreusecases

import org.example.project.data.models.Genre
import org.example.project.data.models.User
import org.example.project.domain.repositories.GenreRepository
import org.koin.core.component.KoinComponent

class GetGenres(private val genreRepository: GenreRepository): KoinComponent {

    @Throws(Exception::class)
    suspend operator fun invoke(authUser: User) : List<Genre> {
        return genreRepository.getGenres(authUser)
    }
}