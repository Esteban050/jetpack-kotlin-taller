package com.example.registroproductos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.registroproductos.Core.Navigation.NavigationWrapper
import com.example.registroproductos.ui.theme.RegistroProductosTheme

// ComponentActivity es la clase base de toda Activity moderna en Android con Jetpack.
// En una app con Compose, normalmente hay UNA sola Activity.
// Las distintas "pantallas" no son Activities separadas, sino Composables diferentes
// que el sistema de navegación intercambia dentro de esta misma Activity.
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // enableEdgeToEdge: permite que el contenido se extienda detrás de la barra de estado
        // y la barra de navegación del sistema (el diseño llega hasta los bordes).
        enableEdgeToEdge()

        setContent {
            // RegistroProductosTheme aplica el tema visual (colores, tipografía) a toda la app.
            RegistroProductosTheme {
                // NavigationWrapper toma el control y decide qué pantalla mostrar.
                NavigationWrapper()
            }
        }
    }
}
