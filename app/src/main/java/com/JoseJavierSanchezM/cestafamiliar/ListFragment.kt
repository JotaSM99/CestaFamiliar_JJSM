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
import androidx.lifecycle.Lifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.JoseJavierSanchezM.cestafamiliar.adapter.ProductoAdapter
import com.JoseJavierSanchezM.cestafamiliar.data.ProductoProvider
import com.JoseJavierSanchezM.cestafamiliar.databinding.FragmentHomeBinding
import com.JoseJavierSanchezM.cestafamiliar.model.Producto

// Pantalla principal que muestra la lista de productos y gestiona el boton flotante FAB
class ListFragment : Fragment(R.layout.fragment_home) {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private var listaCompleta: List<Producto> = ProductoProvider.listaProductos
    private lateinit var adapter: ProductoAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentHomeBinding.bind(view)

        // Configuración inicial del adaptador y del RecyclerView
        adapter = ProductoAdapter(listaCompleta) { producto ->
            val bundle = Bundle().apply {
                putSerializable("producto", producto)
            }
            findNavController().navigate(R.id.action_homeFragment_to_detalleProductoFragment, bundle)
        }

        binding.rvProductos.layoutManager = LinearLayoutManager(requireContext())
        binding.rvProductos.adapter = adapter

        // Evento del Botón Flotante FAB para añadir producto a la cesta
        binding.fabAgregarProducto.setOnClickListener {
            Toast.makeText(requireContext(), "Añadir nuevo producto a la cesta", Toast.LENGTH_SHORT).show()
        }

        // Configuración del menú de opciones mediante MenuHost
        val menuHost: MenuHost = requireActivity()
        menuHost.addMenuProvider(object : MenuProvider {
            override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
                menuInflater.inflate(R.menu.main_menu, menu)

                // Configuración del SearchView para filtrar la lista en tiempo real
                val searchItem = menu.findItem(R.id.action_search)
                val searchView = searchItem?.actionView as? SearchView

                searchView?.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
                    override fun onQueryTextSubmit(query: String?): Boolean = false

                    override fun onQueryTextChange(newText: String?): Boolean {
                        filtrarProductos(newText ?: "")
                        return true
                    }
                })
            }

            override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
                return when (menuItem.itemId) {
                    R.id.action_info -> {
                        Toast.makeText(requireContext(), "CestaFamiliar v1.0 - Aplicación de Compras", Toast.LENGTH_SHORT).show()
                        true
                    }
                    R.id.action_limpiar_cesta -> {
                        actualizarLista(emptyList())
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
    }

    private fun filtrarProductos(query: String) {
        val listaFiltrada = if (query.isEmpty()) {
            listaCompleta
        } else {
            listaCompleta.filter {
                it.nombre.contains(query, ignoreCase = true) ||
                it.categoria.contains(query, ignoreCase = true)
            }
        }
        actualizarLista(listaFiltrada)
    }

    private fun actualizarLista(nuevaLista: List<Producto>) {
        binding.rvProductos.adapter = ProductoAdapter(nuevaLista) { producto ->
            val bundle = Bundle().apply {
                putSerializable("producto", producto)
            }
            findNavController().navigate(R.id.action_homeFragment_to_detalleProductoFragment, bundle)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
