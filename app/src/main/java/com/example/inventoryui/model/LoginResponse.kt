package com.example.inventoryui.model

import kotlinx.serialization.Serializable

@Serializable
data class LoginResponse(
    val token: String? = null,
    val message: String? = null
)
