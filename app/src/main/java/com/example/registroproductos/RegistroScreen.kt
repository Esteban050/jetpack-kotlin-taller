package com.example.registroproductos

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import com.example.registroproductos.data.Producto
import com.example.registroproductos.data.ProductoRepository
import com.example.registroproductos.data.ProductoTipo
import kotlinx.coroutines.launch

// @OptIn indica que usamos APIs marcadas como experimentales en Material3.
// ExposedDropdownMenuBox y TopAppBar aún son experimentales en esta versión.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistroScreen(navegarAtras: () -> Unit) {

    // Estado del formulario: cada variable "recuerda" su valor entre recomposiciones.
    // "by remember { mutableStateOf(...) }" es shorthand para delegación de propiedades.
    // Sin "remember", el valor se reiniciaría a "" cada vez que Compose redibujara la pantalla.
    var nombre by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }
    var tipoSeleccionado by remember { mutableStateOf(ProductoTipo.TECNOLOGIA) }
    var dropdownExpandido by remember { mutableStateOf(false) }

    // Estados para mostrar mensajes de error debajo de cada campo.
    var nombreError by remember { mutableStateOf(false) }
    var precioError by remember { mutableStateOf(false) }

    // SnackbarHostState maneja la cola de Snackbars (mensajes emergentes en la parte inferior).
    val snackbarHostState = remember { SnackbarHostState() }

    // rememberCoroutineScope: crea un CoroutineScope ligado al ciclo de vida del Composable.
    // Lo necesitamos porque showSnackbar es una función suspendida (suspend fun),
    // que solo puede llamarse dentro de una coroutine.
    val scope = rememberCoroutineScope()

    // Scaffold: estructura estándar de pantalla en Material 3.
    // Provee TopAppBar, SnackbarHost, y un área de contenido con el padding correcto.
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Registrar Producto") },
                navigationIcon = {
                    IconButton(onClick = navegarAtras) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->

        // paddingValues: el Scaffold calcula automáticamente el espacio que ocupa
        // la TopAppBar y el Snackbar, y lo entrega aquí para que el contenido no quede tapado.
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 24.dp)
                // verticalScroll: permite hacer scroll si el teclado virtual sube y tapa campos.
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            // --- Vista previa del tipo seleccionado ---
            // Box: contenedor que apila sus hijos (como FrameLayout).
            // Aquí muestra el ícono del tipo seleccionado dentro de un fondo de color.
            // Cada vez que el usuario cambia el tipo en el dropdown, este Box se redibuja
            // porque tipoSeleccionado es un estado (mutableStateOf).
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(
                        // copy(alpha = 0.2f): toma el color base con 20% de opacidad.
                        color = tipoSeleccionado.color.copy(alpha = 0.2f),
                        shape = MaterialTheme.shapes.large
                    ),
                contentAlignment = Alignment.Center
            ) {
                // Icon: dibuja un vector de Material Icons.
                // imageVector viene directamente de la propiedad icono del enum.
                // tint aplica el color del tipo sobre el ícono blanco original.
                Icon(
                    imageVector = tipoSeleccionado.icono,
                    contentDescription = tipoSeleccionado.etiqueta,
                    tint = tipoSeleccionado.color,
                    modifier = Modifier.size(52.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // --- Campo: Nombre ---
            // OutlinedTextField: campo de texto con borde. Cuando tiene error muestra el borde rojo.
            OutlinedTextField(
                value = nombre,
                onValueChange = {
                    nombre = it
                    nombreError = false // Limpia el error cuando el usuario comienza a escribir
                },
                label = { Text("Nombre del producto") },
                isError = nombreError,
                // supportingText: texto que aparece debajo del campo (error o ayuda)
                supportingText = {
                    if (nombreError) Text("El nombre no puede estar vacío")
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            // --- Campo: Precio ---
            // keyboardOptions: KeyboardType.Decimal hace que el teclado muestre números con punto decimal.
            OutlinedTextField(
                value = precio,
                onValueChange = {
                    precio = it
                    precioError = false
                },
                label = { Text("Precio ($)") },
                isError = precioError,
                supportingText = {
                    if (precioError) Text("Ingresa un precio válido mayor a 0")
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            // --- Selector de tipo: Dropdown ---
            // ExposedDropdownMenuBox: componente que combina un TextField con un menú desplegable.
            ExposedDropdownMenuBox(
                expanded = dropdownExpandido,
                onExpandedChange = { dropdownExpandido = it },
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    // Solo muestra la etiqueta; el ícono real va en leadingIcon.
                    value = tipoSeleccionado.etiqueta,
                    onValueChange = {},
                    readOnly = true, // El usuario no escribe aquí, solo elige del menú
                    label = { Text("Tipo de producto") },
                    leadingIcon = {
                        // leadingIcon: ícono al inicio del TextField, muestra el tipo actual.
                        Icon(
                            imageVector = tipoSeleccionado.icono,
                            contentDescription = null,
                            tint = tipoSeleccionado.color
                        )
                    },
                    trailingIcon = {
                        // La flecha que indica que es un dropdown
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = dropdownExpandido)
                    },
                    modifier = Modifier
                        // menuAnchor: le dice al dropdown dónde anclarse (debajo de este TextField)
                        .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                        .fillMaxWidth()
                )

                ExposedDropdownMenu(
                    expanded = dropdownExpandido,
                    onDismissRequest = { dropdownExpandido = false }
                ) {
                    // ProductoTipo.entries devuelve la lista de todos los valores del enum.
                    // Por cada tipo generamos un ítem del menú.
                    ProductoTipo.entries.forEach { tipo ->
                        DropdownMenuItem(
                            // leadingIcon en el ítem del menú muestra el ícono antes del texto
                            leadingIcon = {
                                Icon(
                                    imageVector = tipo.icono,
                                    contentDescription = null,
                                    tint = tipo.color
                                )
                            },
                            text = { Text(tipo.etiqueta) },
                            onClick = {
                                tipoSeleccionado = tipo
                                dropdownExpandido = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // --- Botón Registrar ---
            Button(
                onClick = {
                    // Validación: marcamos error si el campo está vacío o el precio inválido.
                    nombreError = nombre.isBlank()
                    val precioDouble = precio.toDoubleOrNull()
                    precioError = precioDouble == null || precioDouble <= 0

                    // Solo registramos si no hay errores
                    if (!nombreError && !precioError) {
                        ProductoRepository.agregarProducto(
                            Producto(
                                nombre = nombre.trim(), // trim() elimina espacios al inicio y al final
                                precio = precioDouble!!,
                                tipo = tipoSeleccionado
                            )
                        )

                        // Limpiamos el formulario para el siguiente registro
                        nombre = ""
                        precio = ""
                        tipoSeleccionado = ProductoTipo.TECNOLOGIA

                        // scope.launch: lanzamos una coroutine para mostrar el Snackbar.
                        // showSnackbar es suspend, necesita coroutine para no bloquear el hilo principal.
                        scope.launch {
                            snackbarHostState.showSnackbar("Producto registrado correctamente")
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text("Registrar Producto", fontSize = 16.sp)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Muestra en tiempo real cuántos productos hay en memoria.
            // Como productos es un mutableStateListOf, este Text se actualiza automáticamente.
            Text(
                text = "Total registrados: ${ProductoRepository.productos.size}",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
