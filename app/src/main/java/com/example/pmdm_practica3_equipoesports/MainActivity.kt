package com.example.pmdm_practica3_equipoesports

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.example.pmdm_practica3_equipoesports.ui.PantallaAlta
import com.example.pmdm_practica3_equipoesports.ui.PantallaPlantilla
import com.example.pmdm_practica3_equipoesports.ui.theme.PMDMPractica3EquipoEsportsTheme

// ---------- RUTAS: los destinos permitidos ----------
sealed interface Ruta
data object Plantilla : Ruta
data object Alta : Ruta

// ---------- NAVEGACIÓN ----------
@Composable
fun MiAplicacion(equipoViewModel: EquipoViewModel = viewModel()) {
    // La pila de navegación empieza en la plantilla y la pantalla visible siempre es la última
    val backStack = remember { mutableStateListOf<Ruta>(Plantilla) }

    NavDisplay(
        backStack = backStack,
        onBack = {
            if (backStack.size > 1) backStack.removeLastOrNull()   // protege el destino inicial
        },
        entryProvider = entryProvider {
            entry<Plantilla> {
                PantallaPlantilla(
                    jugadores = equipoViewModel.jugadores,
                    onAnadirClick = {
                        // evita apilar dos veces el alta con un doble toque
                        if (backStack.lastOrNull() != Alta) backStack.add(Alta)
                    },
                    onEliminar = { id -> equipoViewModel.eliminarJugador(id) },
                    onEditar = { jugador -> equipoViewModel.editarJugador(jugador) }
                )
            }
            entry<Alta> {
                PantallaAlta(
                    onGuardar = { nombre, nickname, rol, edad, nivel ->
                        // solo si el alta sigue arriba: se añade UNA sola vez
                        if (backStack.lastOrNull() == Alta) {
                            equipoViewModel.anadirJugador(nombre, nickname, rol, edad, nivel)
                            backStack.removeLastOrNull()   // retira el alta y vuelve al listado
                        }
                    },
                    onCancelar = {
                        // descarta los datos: no toca el ViewModel
                        if (backStack.lastOrNull() == Alta) backStack.removeLastOrNull()
                    }
                )
            }
        }
    )
}

// ---------- ARRANQUE ----------
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PMDMPractica3EquipoEsportsTheme {
                Scaffold { margen ->
                    Box(Modifier.padding(margen)) {
                        MiAplicacion()
                    }
                }
            }
        }
    }
}
