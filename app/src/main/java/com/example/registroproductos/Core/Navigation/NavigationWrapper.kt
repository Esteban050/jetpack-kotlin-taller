package com.example.registroproductos.Core.Navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.registroproductos.ConsultaScreen
import com.example.registroproductos.PrincipalScreen
import com.example.registroproductos.RegistroScreen

// NavigationWrapper es el "mapa de rutas" de toda la aplicación.
// Define qué pantalla corresponde a cada ruta y cómo se conectan entre sí.
// Los callbacks (navegarA...) se pasan hacia abajo: cada pantalla recibe
// funciones para navegar, pero no sabe nada de NavController directamente.
@Composable
fun NavigationWrapper() {

    // rememberNavController: crea y recuerda el controlador de navegación.
    // Es quien maneja el historial (back stack) de pantallas.
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screens.Principal // La app siempre inicia en Principal
    ) {

        // composable<T>: le dice al NavHost qué Composable mostrar para la ruta T.
        composable<Screens.Principal> {
            PrincipalScreen(
                navegarARegistro = { navController.navigate(Screens.Registro) },
                navegarAConsulta = { navController.navigate(Screens.Consulta) }
            )
        }

        composable<Screens.Registro> {
            RegistroScreen(
                // popBackStack: saca la pantalla actual del historial y vuelve a la anterior.
                navegarAtras = { navController.popBackStack() }
            )
        }

        composable<Screens.Consulta> {
            ConsultaScreen(
                navegarAtras = { navController.popBackStack() }
            )
        }
    }
}
