package org.example.project.data.services

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import org.example.project.data.LibApi
import org.example.project.data.models.Genre
import org.example.project.data.models.User

private const val path = "/genres"

class GenreService(client: HttpClient): LibApi(client) {

    suspend fun getGenres(authUser: User): List<Genre> {
        return client.get {
            req(path, authUser)
        }.body()
    }

    suspend fun addGenre(genre: Genre, authUser: User): HttpResponse {
        return client.post {
            req(path, authUser)
            setBody(genre)
        }.body()
    }

    suspend fun updateGenre(genre: Genre, id: String, authUser: User): HttpResponse {
        return client.put {
            req("${path}/$id", authUser)
            setBody(genre)
        }.body()
    }

    suspend fun deleteGenre(genre: Genre, authUser: User): HttpResponse {
        return client.delete {
            req(path, authUser)
            setBody(genre)
        }.body()
    }
}