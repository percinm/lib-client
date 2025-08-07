package org.example.project.domain.repositories

import io.ktor.client.statement.HttpResponse
import org.example.project.data.models.Genre
import org.example.project.data.models.User

interface GenreRepository {
    suspend fun getGenres(authUser: User): List<Genre>
    suspend fun addGenre(genre: Genre, authUser: User): HttpResponse
    suspend fun updateGenre(genre: Genre, id: String, authUser: User): HttpResponse
    suspend fun deleteGenre(genre: Genre, authUser: User): HttpResponse
}