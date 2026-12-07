
package com.example.myapplication.model

data class AuthRequest(
    val username: String? = null,
    val email: String,
    val password: String
)

data class AuthResponse(
    val message: String,
    val token: String? = null,
    val user: AuthUser? = null,
    val data: AuthUser? = null
)

data class AuthUser(
    val id: String? = null,
    val username: String? = null,
    val email: String? = null
)
