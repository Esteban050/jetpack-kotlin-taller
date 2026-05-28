package com.example.registroproductos

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.registroproductos.data.Producto
import com.example.registroproductos.data.ProductoRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConsultaScreen(navegarAtras: () -> Unit) {

    // Leemos la lista directamente del Singleton.
    // Como es un mutableStateListOf, Compose sabe que debe redibujar esta pantalla
    // cada vez que se agregue un producto nuevo (aunque no estemos en RegistroScreen).
    val productos = ProductoRepository.productos

    Scaffold(
        topBar = {
            TopAppBar(
                // El título muestra en tiempo real cuántos productos hay
                title = { Text("Productos (${productos.size})") },
                navigationIcon = {
                    IconButton(onClick = navegarAtras) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->

        if (productos.isEmpty()) {
            // Pantalla vacía: cuando no hay nada registrado, mostramos un mensaje centrado.
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "", fontSize = 64.sp)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "No hay productos registrados",
                        fontSize = 18.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Ve a Registrar Producto para agregar uno",
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            // LazyColumn: equivalente a RecyclerView en el mundo Compose.
            // "Lazy" significa que solo renderiza los elementos visibles en pantalla,
            // no carga todos a la vez. Ideal para listas largas y eficiente en memoria.
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 16.dp),
                // spacedBy: agrega espacio automático entre cada elemento de la lista
                verticalArrangement = Arrangement.spacedBy(12.dp),
                // contentPadding: espacio extra al inicio y al final de la lista
                contentPadding = PaddingValues(vertical = 16.dp)
            ) {
                // items(): genera un Composable por cada elemento de la lista.
                // El parámetro del bloque (producto) es el elemento actual de la iteración.
                items(productos) { producto ->
                    ProductoCard(producto = producto)
                }
            }
        }
    }
}

// ProductoCard es un Composable separado para representar cada tarjeta de producto.
// Separarlo de ConsultaScreen mejora la legibilidad y permite reutilizarlo si fuera necesario.
@Composable
fun ProductoCard(producto: Producto) {
    // Card: contenedor con sombra, bordes redondeados y elevación (Material 3).
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        // Row: organiza los hijos uno al lado del otro (eje horizontal).
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Cuadro de imagen: muestra el ícono del tipo en un fondo con el color del tipo.
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .background(
                        color = producto.tipo.color.copy(alpha = 0.15f),
                        shape = MaterialTheme.shapes.medium
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = producto.tipo.icono,
                    contentDescription = producto.tipo.etiqueta,
                    tint = producto.tipo.color,
                    modifier = Modifier.size(36.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            // Column dentro del Row: información del producto (ocupa el espacio restante).
            // weight(1f): hace que este Column tome todo el ancho disponible después del emoji.
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = producto.nombre,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(4.dp))

                // "%.2f".format(precio): formatea el número con exactamente 2 decimales.
                Text(
                    text = "$ ${"%.2f".format(producto.precio)}",
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Medium
                )

                Spacer(modifier = Modifier.height(6.dp))

                // Badge (etiqueta) del tipo: Surface pequeño con el color del tipo.
                Surface(
                    color = producto.tipo.color.copy(alpha = 0.15f),
                    shape = MaterialTheme.shapes.small
                ) {
                    Text(
                        text = producto.tipo.etiqueta,
                        fontSize = 12.sp,
                        color = producto.tipo.color,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
            }
        }
    }
}
