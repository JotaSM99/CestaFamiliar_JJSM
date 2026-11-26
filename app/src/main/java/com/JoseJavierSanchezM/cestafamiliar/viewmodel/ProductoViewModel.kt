package com.JoseJavierSanchezM.cestafamiliar.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.JoseJavierSanchezM.cestafamiliar.data.ProductoProvider
import com.JoseJavierSanchezM.cestafamiliar.model.Producto

// ViewModel según arquitectura MVVM para gestionar la lista de productos y preservar el estado ante rotación de pantalla
class ProductoViewModel : ViewModel() {

    private val _productos = MutableLiveData<List<Producto>>()
    val productos: LiveData<List<Producto>> get() = _productos

    private val _productoSeleccionado = MutableLiveData<Producto?>()
    val productoSeleccionado: LiveData<Producto?> get() = _productoSeleccionado

    init {
        cargarProductos()
    }

    private fun cargarProductos() {
        _productos.value = ProductoProvider.listaProductos
    }

    fun seleccionarProducto(producto: Producto) {
        _productoSeleccionado.value = producto
    }
}
