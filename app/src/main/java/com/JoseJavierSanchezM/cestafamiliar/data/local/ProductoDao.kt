package com.JoseJavierSanchezM.cestafamiliar.data.local

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

// Interfaz DAO para consultar y manipular la tabla 'productos' en Room
@Dao
interface ProductoDao {

    @Query("SELECT * FROM productos ORDER BY id ASC")
    fun obtenerTodosLosProductos(): LiveData<List<ProductoEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarProducto(producto: ProductoEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarProductos(productos: List<ProductoEntity>)

    @Delete
    suspend fun eliminarProducto(producto: ProductoEntity)

    @Query("DELETE FROM productos")
    suspend fun eliminarTodosLosProductos()
}
