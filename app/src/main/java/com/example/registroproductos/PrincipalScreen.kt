package com.example.registroproductos

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// PrincipalScreen es un Composable stateless (sin estado propio).
// "Stateless" significa que no guarda información interna: solo recibe datos y callbacks.
// Los dos parámetros son funciones lambda: cuando el usuario presiona un botón,
// esta pantalla llama a la función correspondiente. Quién naviga de verdad es el NavigationWrapper.
@Composable
fun PrincipalScreen(
    navegarARegistro: () -> Unit,
    navegarAConsulta: () -> Unit
) {
    // Column: organiza los hijos uno debajo del otro (eje vertical).
    // fillMaxSize: el Column ocupa todo el espacio disponible de la pantalla.
    // Arrangement.Center: centra los hijos verticalmente.
    // horizontalAlignment: centra los hijos horizontalmente.
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = " Registro de Productos",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "¿Qué deseas hacer?",
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(48.dp))

        // Button: botón con fondo relleno (estilo primario de Material 3).
        // onClick recibe directamente el callback, sin lambda extra innecesaria.
        Button(
            onClick = navegarARegistro,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text(text = " Registrar Producto", fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // OutlinedButton: variante con borde pero sin relleno, para acción secundaria.
        OutlinedButton(
            onClick = navegarAConsulta,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text(text = " Ver Productos Registrados", fontSize = 16.sp)
        }
    }
}
