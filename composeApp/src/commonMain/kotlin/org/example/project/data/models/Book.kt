package org.example.project.data.models

import kotlinx.serialization.Serializable

@Serializable
data class Book(
    val isbn: String,
    val name: String,
    val author: String,
    val publisher: String,
    val publicationYear: String,
    val pageCount: String,
    val row: String,
    val column: String,
    val isActive: Boolean
)
