package com.JoseJavierSanchezM.cestafamiliar

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.NavigationUI
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.JoseJavierSanchezM.cestafamiliar.databinding.ActivityMainBinding

// Actividad principal que sirve de contenedor con DrawerLayout, NavigationView y BottomNavigationView
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var appBarConfiguration: AppBarConfiguration

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Inflamos el diseño principal usando ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configurar la Toolbar como ActionBar
        setSupportActionBar(binding.toolbar)

        val navHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as? NavHostFragment
        val navController = navHostFragment?.navController

        navController?.let { controller ->
            // Configurar el AppBarConfiguration conectando los destinos principales con el DrawerLayout
            appBarConfiguration = AppBarConfiguration(
                setOf(R.id.homeFragment, R.id.preferencesFragment, R.id.contactoFragment),
                binding.drawerLayout
            )

            // Vincular la Toolbar, NavigationView y BottomNavigationView con el NavController
            setupActionBarWithNavController(controller, appBarConfiguration)
            binding.navigationView.setupWithNavController(controller)
            binding.bottomNavigation.setupWithNavController(controller)

            // Mostrar u ocultar la Toolbar y la barra inferior según el destino
            controller.addOnDestinationChangedListener { _, destination, _ ->
                when (destination.id) {
                    R.id.homeFragment, R.id.preferencesFragment, R.id.contactoFragment -> {
                        binding.bottomNavigation.isVisible = true
                        binding.toolbar.isVisible = true
                    }
                    R.id.splashFragment, R.id.loginFragment, R.id.crearCuentaFragment, R.id.loginErrorFragment -> {
                        binding.bottomNavigation.isVisible = false
                        binding.toolbar.isVisible = false
                    }
                    else -> {
                        binding.bottomNavigation.isVisible = false
                        binding.toolbar.isVisible = true
                    }
                }
            }
        }

        // Ajustamos los márgenes con la barra de estado del sistema
        ViewCompat.setOnApplyWindowInsetsListener(binding.drawerLayout) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    // Maneja la navegación superior y la apertura del menú lateral Drawer
    override fun onSupportNavigateUp(): Boolean {
        val navHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as? NavHostFragment
        val navController = navHostFragment?.navController
        return (navController?.let { NavigationUI.navigateUp(it, appBarConfiguration) } == true) || super.onSupportNavigateUp()
    }
}
