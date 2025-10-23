package com.creardev.botreclamovecinal.network

// Models for ReqRes login
// Endpoint: POST https://reqres.in/api/login
// Body: { "email": "...", "password": "..." }
// Response: { "token": "..." }

data class LoginRequest(
    val email: String,
    val password: String
)

data class LoginResponse(
    val token: String
)
