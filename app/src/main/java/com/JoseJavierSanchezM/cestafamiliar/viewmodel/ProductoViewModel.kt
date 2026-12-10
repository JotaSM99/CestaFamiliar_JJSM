package com.JoseJavierSanchezM.cestafamiliar.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.JoseJavierSanchezM.cestafamiliar.data.ProductoProvider
import com.JoseJavierSanchezM.cestafamiliar.data.ProductoRepository
import com.JoseJavierSanchezM.cestafamiliar.data.local.AppDatabase
import com.JoseJavierSanchezM.cestafamiliar.model.Producto
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

// ViewModel que conecta el repositorio de Room con la interfaz de usuario siguiendo la arquitectura MVVM
class ProductoViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ProductoRepository
    val productos: LiveData<List<Producto>>

    private val _productoSeleccionado = MutableLiveData<Producto?>()
    val productoSeleccionado: LiveData<Producto?> get() = _productoSeleccionado

    init {
        val productoDao = AppDatabase.getDatabase(application).productoDao()
        repository = ProductoRepository(productoDao)
        productos = repository.todosLosProductos

        // Poblamos la base de datos inicial con los productos de prueba si está vacía
        inicializarDatosSiEsNecesario()
    }

    private fun inicializarDatosSiEsNecesario() {
        viewModelScope.launch(Dispatchers.IO) {
            repository.insertarListaInicial(ProductoProvider.listaProductos)
        }
    }

    fun seleccionarProducto(producto: Producto) {
        _productoSeleccionado.value = producto
    }

    fun insertarProducto(producto: Producto) = viewModelScope.launch(Dispatchers.IO) {
        repository.insertar(producto)
    }

    fun eliminarProducto(producto: Producto) = viewModelScope.launch(Dispatchers.IO) {
        repository.eliminar(producto)
    }

    fun eliminarTodosLosProductos() = viewModelScope.launch(Dispatchers.IO) {
        repository.eliminarTodos()
    }
}
