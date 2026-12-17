package com.JoseJavierSanchezM.cestafamiliar

import android.os.Bundle
import androidx.preference.PreferenceFragmentCompat

// Fragmento de Preferencias / Ajustes de la aplicación
class PreferencesFragment : PreferenceFragmentCompat() {

    override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
        setPreferencesFromResource(R.xml.preferences, rootKey)
    }
}
