package com.JoseJavierSanchezM.cestafamiliar

import android.os.Bundle
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.widget.Toast
import androidx.appcompat.widget.SearchView
import androidx.core.view.MenuHost
import androidx.core.view.MenuProvider
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.JoseJavierSanchezM.cestafamiliar.adapter.ProductoAdapter
import com.JoseJavierSanchezM.cestafamiliar.databinding.FragmentHomeBinding
import com.JoseJavierSanchezM.cestafamiliar.viewmodel.ProductoViewModel

// Pantalla principal que muestra los productos en tiempo real cargados desde Room Database
class ListFragment : Fragment(R.layout.fragment_home) {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    // ViewModel que conecta con Room Database mediante la arquitectura MVVM
    private val viewModel: ProductoViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentHomeBinding.bind(view)

        // Configuración del menú de opciones mediante MenuHost
        val menuHost: MenuHost = requireActivity()
        menuHost.addMenuProvider(object : MenuProvider {
            override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
                menuInflater.inflate(R.menu.main_menu, menu)

                // Configuración del SearchView para filtrar la lista en tiempo real como en el ejemplo
                val searchItem = menu.findItem(R.id.action_search)
                val searchView = searchItem?.actionView as? SearchView

                searchView?.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
                    override fun onQueryTextSubmit(query: String?): Boolean = false

                    override fun onQueryTextChange(newText: String?): Boolean {
                        viewModel.filtrarProductos(newText ?: "")
                        return true
                    }
                })
            }

            override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
                return when (menuItem.itemId) {
                    R.id.action_info -> {
                        Toast.makeText(requireContext(), "CestaFamiliar v1.0 - Con persistencia Room", Toast.LENGTH_SHORT).show()
                        true
                    }
                    R.id.action_limpiar_cesta -> {
                        viewModel.eliminarTodosLosProductos()
                        Toast.makeText(requireContext(), "Cesta de la compra restablecida", Toast.LENGTH_SHORT).show()
                        true
                    }
                    R.id.action_logout -> {
                        findNavController().navigate(R.id.splashFragment)
                        true
                    }
                    else -> false
                }
            }
        }, viewLifecycleOwner, Lifecycle.State.RESUMED)

        // Inicializamos el RecyclerView
        binding.rvProductos.layoutManager = LinearLayoutManager(requireContext())

        // Observamos los productos persistidos en la base de datos Room en tiempo real
        viewModel.productos.observe(viewLifecycleOwner) { listaProductos ->
            binding.rvProductos.adapter = ProductoAdapter(listaProductos) { producto ->
                viewModel.seleccionarProducto(producto)
                val bundle = Bundle().apply {
                    putSerializable("producto", producto)
                }
                findNavController().navigate(R.id.action_homeFragment_to_detalleProductoFragment, bundle)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
