package com.example.registroproductos.data

import androidx.compose.runtime.mutableStateListOf

// object: define un Singleton en Kotlin.
// Un Singleton es una clase que tiene exactamente UNA instancia durante toda la vida de la app.
// Aquí lo usamos para tener una lista de productos compartida entre todas las pantallas,
// sin necesidad de ViewModel ni base de datos.
object ProductoRepository {

    // mutableStateListOf: es como una lista normal (MutableList) pero con un superpoder:
    // Compose la observa de forma automática. Cuando se agrega o elimina un producto,
    // cualquier pantalla que esté usando esta lista se redibuja (recompone) sola.
    // Esto es lo que hace que la ConsultaScreen muestre los productos actualizados.
    val productos = mutableStateListOf<Producto>()

    fun agregarProducto(producto: Producto) {
        productos.add(producto)
    }
}
