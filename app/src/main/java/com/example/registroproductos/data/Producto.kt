package com.example.registroproductos.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Checkroom
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Laptop
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

// enum class: define un conjunto fijo de valores posibles.
// Cada valor del enum representa un tipo de producto y tiene tres propiedades:
//   - etiqueta: el nombre visible para el usuario
//   - icono: el vector de Material Icons Extended que representa visualmente el tipo
//   - color: el color asociado para diferenciarlo visualmente
enum class ProductoTipo(
    val etiqueta: String,
    val icono: ImageVector,
    val color: Color
) {
    TECNOLOGIA("Tecnología", Icons.Filled.Laptop, Color(0xFF1565C0)),
    ROPA("Ropa", Icons.Filled.Checkroom, Color(0xFF6A1B9A)),
    ALIMENTOS("Alimentos", Icons.Filled.Restaurant, Color(0xFF2E7D32)),
    HOGAR("Hogar", Icons.Filled.Home, Color(0xFFE65100))
}

// data class: clase diseñada para guardar datos.
// Kotlin genera automáticamente equals(), hashCode() y toString() basados en las propiedades.
// Un Producto tiene tres datos: su nombre, su precio y su tipo.
data class Producto(
    val nombre: String,
    val precio: Double,
    val tipo: ProductoTipo
)
