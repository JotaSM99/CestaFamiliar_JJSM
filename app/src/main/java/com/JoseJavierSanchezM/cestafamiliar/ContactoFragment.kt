package com.JoseJavierSanchezM.cestafamiliar

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.Fragment
import com.JoseJavierSanchezM.cestafamiliar.databinding.FragmentContactoBinding

// Fragmento para la pantalla de Contacto e integración de Intent implícito para el envío de correos
class ContactoFragment : Fragment(R.layout.fragment_contacto) {

    private var _binding: FragmentContactoBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentContactoBinding.bind(view)

        // Limpiamos los mensajes de error al escribir con doOnTextChanged
        binding.etContactoNombre.doOnTextChanged { _, _, _, _ -> binding.tilContactoNombre.error = null }
        binding.etContactoEmail.doOnTextChanged { _, _, _, _ -> binding.tilContactoEmail.error = null }
        binding.etContactoAsunto.doOnTextChanged { _, _, _, _ -> binding.tilContactoAsunto.error = null }
        binding.etContactoMensaje.doOnTextChanged { _, _, _, _ -> binding.tilContactoMensaje.error = null }

        binding.btnContactoEnviar.setOnClickListener {
            val nombre = binding.etContactoNombre.text?.toString()?.trim() ?: ""
            val email = binding.etContactoEmail.text?.toString()?.trim() ?: ""
            val asunto = binding.etContactoAsunto.text?.toString()?.trim() ?: ""
            val mensaje = binding.etContactoMensaje.text?.toString()?.trim() ?: ""

            var hasError = false
            if (nombre.isEmpty()) {
                binding.tilContactoNombre.error = "Nombre requerido"
                hasError = true
            }
            if (email.isEmpty()) {
                binding.tilContactoEmail.error = "Email requerido"
                hasError = true
            }
            if (asunto.isEmpty()) {
                binding.tilContactoAsunto.error = "Asunto requerido"
                hasError = true
            }
            if (mensaje.isEmpty()) {
                binding.tilContactoMensaje.error = "Mensaje requerido"
                hasError = true
            }

            if (!hasError) {
                enviarCorreo(email, asunto, "De: $nombre ($email)\n\n$mensaje")
            }
        }
    }

    private fun enviarCorreo(email: String, asunto: String, contenido: String) {
        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:soporte@cestafamiliar.com")
            putExtra(Intent.EXTRA_EMAIL, arrayOf(email))
            putExtra(Intent.EXTRA_SUBJECT, asunto)
            putExtra(Intent.EXTRA_TEXT, contenido)
        }

        try {
            startActivity(Intent.createChooser(intent, "Enviar correo con..."))
        } catch (e: Exception) {
            Toast.makeText(requireContext(), "No se encontró aplicación de correo", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
