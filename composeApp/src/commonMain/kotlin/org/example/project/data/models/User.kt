package org.example.project.data.models

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val kNo: String,
    val name: String? = null,
    val email: String? = null,
    val phone: String? = null,
    val password: String? = null,
    val role: UserRole? = null,
    val isActive: Boolean? = null
){
    enum class UserRole {
        SUPER_USER, LIBRARY_STAFF, VISITOR
    }
}