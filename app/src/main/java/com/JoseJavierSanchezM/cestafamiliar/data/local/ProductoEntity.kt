package com.JoseJavierSanchezM.cestafamiliar.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.JoseJavierSanchezM.cestafamiliar.model.Producto

// Entidad de Room que representa la tabla 'productos' en la base de datos local
@Entity(tableName = "productos")
data class ProductoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombre: String,
    val categoria: String,
    val cantidad: Int,
    val precio: Double,
    val descripcion: String,
    val imagenResId: Int
)

// Función de extensión para convertir de entidad Room a modelo de dominio
fun ProductoEntity.toProducto(): Producto {
    return Producto(
        id = id,
        nombre = nombre,
        categoria = categoria,
        cantidad = cantidad,
        precio = precio,
        descripcion = descripcion,
        imagenResId = imagenResId
    )
}

// Función de extensión para convertir de modelo de dominio a entidad Room
fun Producto.toEntity(): ProductoEntity {
    return ProductoEntity(
        id = id,
        nombre = nombre,
        categoria = categoria,
        cantidad = cantidad,
        precio = precio,
        descripcion = descripcion,
        imagenResId = imagenResId
    )
}
