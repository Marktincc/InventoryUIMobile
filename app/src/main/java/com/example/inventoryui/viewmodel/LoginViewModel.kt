package com.example.inventoryui.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inventoryui.data.SessionManager
import com.example.inventoryui.model.LoginResponse
import com.example.inventoryui.network.UserRepository
import com.example.inventoryui.ui.login.LoginUiState
import es.dmoral.toasty.Toasty
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LoginViewModel(private val appContext: Context) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState = _uiState.asStateFlow()

    fun onCorreoChange(correo: String) {
        _uiState.value = _uiState.value.copy(correo = correo)
    }

    fun onPasswordChange(password: String) {
        _uiState.value = _uiState.value.copy(password = password)
    }

    fun onDateChange(timestamp: Long) {
        _uiState.value = _uiState.value.copy(selectedDate = timestamp)
    }

    fun login(onSuccess: () -> Unit) {
        val correo = _uiState.value.correo
        val password = _uiState.value.password

        if (correo.isBlank() || password.isBlank()) {
            Toasty.warning(appContext, "Correo y contraseña son obligatorios").show()
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)

            val result = UserRepository.login(appContext, correo, password)
            result.onSuccess { response ->
                if (!response.token.isNullOrEmpty()) {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        success = true,
                        token = response.token
                    )
                    Toasty.success(appContext, "Login Exitoso").show()
                    // Guardar fecha
                    SessionManager.saveLoginDate(appContext, _uiState.value.selectedDate)
                    onSuccess()
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = response.message ?: "Error desconocido"
                    )
                    Toasty.error(appContext, response.message ?: "Error desconocido").show()
                }
            }.onFailure { throwable ->
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = throwable.localizedMessage ?: "Error desconocido"
                )
                Toasty.error(appContext, throwable.localizedMessage ?: "Error desconocido").show()
            }
        }
    }
}
