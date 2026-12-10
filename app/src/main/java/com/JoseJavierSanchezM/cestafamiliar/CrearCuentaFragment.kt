package com.JoseJavierSanchezM.cestafamiliar

import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.Toast
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.JoseJavierSanchezM.cestafamiliar.databinding.ActivityCrearcuentaBinding
import com.JoseJavierSanchezM.cestafamiliar.uistate.RegistroUiEvent
import com.JoseJavierSanchezM.cestafamiliar.uistate.RegistroUiState

// Pantalla para registrar una nueva cuenta con RegistroUiState y eventos doOnTextChanged
class CrearCuentaFragment : Fragment(R.layout.activity_crearcuenta) {

    private var _binding: ActivityCrearcuentaBinding? = null
    private val binding get() = _binding!!

    // Estado de la interfaz de Registro
    private var uiState = RegistroUiState()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = ActivityCrearcuentaBinding.bind(view)

        // Eventos doOnTextChanged para actualizar el estado al cambiar letras en los campos
        binding.etNombre.doOnTextChanged { text, _, _, _ ->
            onEvent(RegistroUiEvent.NombreChanged(text?.toString() ?: ""))
        }

        binding.etEmail.doOnTextChanged { text, _, _, _ ->
            onEvent(RegistroUiEvent.EmailChanged(text?.toString() ?: ""))
        }

        binding.etPassword.doOnTextChanged { text, _, _, _ ->
            onEvent(RegistroUiEvent.PasswordChanged(text?.toString() ?: ""))
        }

        binding.btnRegistrarse.setOnClickListener {
            onEvent(RegistroUiEvent.Submit)
        }
    }

    // Procesa los eventos del usuario - TODO
    private fun onEvent(event: RegistroUiEvent) {
        when (event) {
            is RegistroUiEvent.NombreChanged -> {
                uiState = uiState.copy(nombre = event.nombre, nombreError = null)
                binding.tilNombre.error = null
            }
            is RegistroUiEvent.EmailChanged -> {
                uiState = uiState.copy(email = event.email, emailError = null)
                binding.tilEmail.error = null
            }
            is RegistroUiEvent.PasswordChanged -> {
                uiState = uiState.copy(password = event.password, passwordError = null)
                binding.tilPassword.error = null
            }
            RegistroUiEvent.Submit -> {
                val esNombreValido = validarNombre(uiState.nombre)
                val esEmailValido = validarEmail(uiState.email)
                val esPasswordValida = validarPassword(uiState.password)

                if (esNombreValido && esEmailValido && esPasswordValida) {
                    uiState = uiState.copy(isRegistroSuccessful = true)
                    findNavController().navigate(R.id.action_crearCuentaFragment_to_homeFragment)
                } else {
                    val errorMsg = "Por favor, completa correctamente los campos obligatorios"
                    if (!esNombreValido) binding.tilNombre.error = "Nombre requerido"
                    if (!esEmailValido) binding.tilEmail.error = "Email no válido"
                    if (!esPasswordValida) binding.tilPassword.error = "Mínimo 4 caracteres"
                    Toast.makeText(requireContext(), errorMsg, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    // Funciones de validación
    fun validarNombre(nombre: String): Boolean = nombre.trim().isNotEmpty()

    fun validarEmail(email: String): Boolean =
        email.trim().isNotEmpty() && Patterns.EMAIL_ADDRESS.matcher(email).matches()

    fun validarPassword(password: String): Boolean = password.trim().length >= 4

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
