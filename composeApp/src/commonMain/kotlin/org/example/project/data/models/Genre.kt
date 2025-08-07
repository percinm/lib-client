package org.example.project.data.models

import kotlinx.serialization.Serializable

@Serializable
data class Genre(
    val id: String? = null,
    val name: String,
    val floor: String,
    val bookshelfNumber: String
)