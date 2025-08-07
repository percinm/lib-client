package org.example.project.domain.usecases.genreusecases

import io.ktor.client.statement.HttpResponse
import org.example.project.data.models.Genre
import org.example.project.data.models.User
import org.example.project.domain.repositories.GenreRepository
import org.koin.core.component.KoinComponent

class UpdateGenre(private val genreRepository: GenreRepository): KoinComponent {

    @Throws(Exception::class)
    suspend operator fun invoke(genre: Genre, id: String, authUser: User) : HttpResponse {
        return genreRepository.updateGenre(genre, id, authUser)
    }
}