package com.JoseJavierSanchezM.cestafamiliar.uistate

// Estado de la interfaz de usuario para la pantalla de Registro
data class RegistroUiState(
    val nombre: String = "",
    val email: String = "",
    val password: String = "",
    val nombreError: String? = null,
    val emailError: String? = null,
    val passwordError: String? = null,
    val isRegistroSuccessful: Boolean = false
)

// Interfaz e inscripciones de eventos para el Registro
sealed interface RegistroUiEvent {
    data class NombreChanged(val nombre: String) : RegistroUiEvent
    data class EmailChanged(val email: String) : RegistroUiEvent
    data class PasswordChanged(val password: String) : RegistroUiEvent
    object Submit : RegistroUiEvent
}
