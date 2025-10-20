package com.example.edufinnsu.data.model

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val id: String? = null,
    val full_name: String = "",
    val email: String = "",
    val password: String? = null,
    val role: String = "orangtua",
    val created_at: String? = null
)
