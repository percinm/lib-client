package org.example.project.data.repositoryImpls

import io.ktor.client.statement.HttpResponse
import org.example.project.data.models.Genre
import org.example.project.data.models.User
import org.example.project.data.services.GenreService
import org.example.project.domain.repositories.GenreRepository

class GenreRepoImpl(private val service: GenreService): GenreRepository {
    override suspend fun getGenres(authUser: User): List<Genre> {
        return service.getGenres(authUser)
    }

    override suspend fun addGenre(genre: Genre, authUser: User): HttpResponse {
        return service.addGenre(genre, authUser)
    }

    override suspend fun updateGenre(genre: Genre, id: String, authUser: User): HttpResponse {
        return service.updateGenre(genre, id, authUser)
    }

    override suspend fun deleteGenre(genre: Genre, authUser: User): HttpResponse {
        return service.deleteGenre(genre, authUser)
    }
}