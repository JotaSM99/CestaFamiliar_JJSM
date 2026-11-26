package com.JoseJavierSanchezM.cestafamiliar.uistate

// Estado de la interfaz de usuario para la pantalla de Login
data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val emailError: String? = null,
    val passwordError: String? = null,
    val isLoginSuccessful: Boolean = false
)

// Interfaz e inscripciones de eventos para el Login
sealed interface LoginUiEvent {
    data class EmailChanged(val email: String) : LoginUiEvent
    data class PasswordChanged(val password: String) : LoginUiEvent
    object Submit : LoginUiEvent
}
