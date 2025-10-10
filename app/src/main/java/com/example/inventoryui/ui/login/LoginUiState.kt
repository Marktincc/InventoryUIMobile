package com.example.inventoryui.ui.login

data class LoginUiState(
    val correo: String = "",
    val password: String = "",
    val selectedDate: Long = System.currentTimeMillis(),
    val isLoading: Boolean = false,
    val success: Boolean = false,
    val token: String? = null,
    val errorMessage: String? = null
)
