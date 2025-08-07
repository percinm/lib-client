package org.example.project.data.models

import kotlinx.serialization.Serializable

@Serializable
data class BookWithGenres(
    val book: Book,
    val genres: List<Genre>
)
