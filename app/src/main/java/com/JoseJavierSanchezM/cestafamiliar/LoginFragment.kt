package com.JoseJavierSanchezM.cestafamiliar

import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.Toast
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.JoseJavierSanchezM.cestafamiliar.databinding.ActivityLoginBinding
import com.JoseJavierSanchezM.cestafamiliar.uistate.LoginUiEvent
import com.JoseJavierSanchezM.cestafamiliar.uistate.LoginUiState

// Pantalla para iniciar sesión con estado LoginUiState y eventos doOnTextChanged
class LoginFragment : Fragment(R.layout.activity_login) {

    private var _binding: ActivityLoginBinding? = null
    private val binding get() = _binding!!

    // Estado del formulario de Login
    private var uiState = LoginUiState()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = ActivityLoginBinding.bind(view)

        // Evento doOnTextChanged para actualizar el estado al añadir o eliminar caracteres en el email
        binding.etEmail.doOnTextChanged { text, _, _, _ ->
            onEvent(LoginUiEvent.EmailChanged(text?.toString() ?: ""))
        }

        // Evento doOnTextChanged para actualizar el estado al añadir o eliminar caracteres en la contraseña
        binding.etPassword.doOnTextChanged { text, _, _, _ ->
            onEvent(LoginUiEvent.PasswordChanged(text?.toString() ?: ""))
        }

        binding.tvRecuperarContrasena.setOnClickListener {
            findNavController().navigate(R.id.action_loginFragment_to_recuPasswordFragment)
        }

        binding.btnAcceder.setOnClickListener {
            onEvent(LoginUiEvent.Submit)
        }
    }

    // Gestiona los eventos de la interfaz
    private fun onEvent(event: LoginUiEvent) {
        when (event) {
            is LoginUiEvent.EmailChanged -> {
                uiState = uiState.copy(email = event.email, emailError = null)
                binding.tilEmail.error = null
            }
            is LoginUiEvent.PasswordChanged -> {
                uiState = uiState.copy(password = event.password, passwordError = null)
                binding.tilPassword.error = null
            }
            LoginUiEvent.Submit -> {
                val esEmailValido = validarEmail(uiState.email)
                val esPasswordValida = validarPassword(uiState.password)

                if (esEmailValido && esPasswordValida) {
                    uiState = uiState.copy(isLoginSuccessful = true)
                    findNavController().navigate(R.id.action_loginFragment_to_homeFragment)
                } else {
                    val errorMsg = getString(R.string.error_credenciales)
                    if (!esEmailValido) binding.tilEmail.error = errorMsg
                    if (!esPasswordValida) binding.tilPassword.error = errorMsg
                    Toast.makeText(requireContext(), errorMsg, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    // Función para validar el campo email
    fun validarEmail(email: String): Boolean {
        return email.isNotEmpty() && Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    // Función para validar el campo contraseña
    fun validarPassword(password: String): Boolean {
        return password.length >= 4
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
