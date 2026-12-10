package com.JoseJavierSanchezM.cestafamiliar.data

import androidx.lifecycle.LiveData
import androidx.lifecycle.map
import com.JoseJavierSanchezM.cestafamiliar.data.local.ProductoDao
import com.JoseJavierSanchezM.cestafamiliar.data.local.toEntity
import com.JoseJavierSanchezM.cestafamiliar.data.local.toProducto
import com.JoseJavierSanchezM.cestafamiliar.model.Producto

// Repositorio que orquesta el acceso a datos conectando la base de datos Room con la aplicacion
class ProductoRepository(private val productoDao: ProductoDao) {

    // Observa todos los productos de la base de datos y los convierte al modelo de dominio
    val todosLosProductos: LiveData<List<Producto>> =
        productoDao.obtenerTodosLosProductos().map { listaEntidades ->
            listaEntidades.map { it.toProducto() }
        }

    // Inserta un nuevo producto en la base de datos
    suspend fun insertar(producto: Producto) {
        productoDao.insertarProducto(producto.toEntity())
    }

    // Inserta una lista inicial de productos
    suspend fun insertarListaInicial(productos: List<Producto>) {
        productoDao.insertarProductos(productos.map { it.toEntity() })
    }

    // Elimina un producto de la base de datos
    suspend fun eliminar(producto: Producto) {
        productoDao.eliminarProducto(producto.toEntity())
    }

    // Elimina todos los productos de la base de datos
    suspend fun eliminarTodos() {
        productoDao.eliminarTodosLosProductos()
    }
}
