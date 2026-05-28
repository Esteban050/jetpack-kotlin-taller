package com.example.registroproductos.Core.Navigation

import kotlinx.serialization.Serializable

// Cada objeto aquí representa una pantalla (ruta) de la app.
// @Serializable permite que Navigation Compose convierta el objeto a/desde texto
// para manejar el historial de navegación (back stack) de forma segura.
// Usar objetos tipados en vez de Strings evita errores de escritura en los nombres de rutas.
class Screens {

    @Serializable
    object Principal // Pantalla de inicio

    @Serializable
    object Registro  // Formulario de registro de producto

    @Serializable
    object Consulta  // Lista de productos registrados
}
