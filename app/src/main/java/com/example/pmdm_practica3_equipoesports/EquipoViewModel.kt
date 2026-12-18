package com.example.pmdm_practica3_equipoesports

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.pmdm_practica3_equipoesports.data.Jugador

/**
 * ViewModel ÚNICO compartido por las dos pantallas.
 * Sobrevive al giro de pantalla (la Activity se recrea, el ViewModel no),
 * así que la plantilla se conserva sin rememberSaveable.
 */
class EquipoViewModel : ViewModel() {

    // Lista observable PRIVADA: solo el ViewModel puede modificarla
    private val _jugadores = mutableStateListOf(
        Jugador(1, "Alexia Putellas", "La Reina", "Centrocampista", 21, 87, R.drawable.foto1),
        Jugador(2, "Aitana Bonmatí", "Aiti", "Centrocampista", 24, 91, R.drawable.foto2),
        Jugador(3, "Salma Paralluelo", "La Bala", "Delantera", 20, 84, R.drawable.foto3),
        Jugador(4, "Irene Paredes", "El Muro", "Defensa", 23, 89, R.drawable.foto4)
    )

    // Las pantallas solo pueden LEER la lista
    val jugadores: List<Jugador>
        get() = _jugadores

    // Siguiente identificador: solo sube -> id único aunque se borren jugadores
    private var siguienteId = 5

    fun anadirJugador(nombre: String, nickname: String, rol: String, edad: Int, nivel: Int) {
        _jugadores.add(Jugador(siguienteId, nombre, nickname, rol, edad, nivel))
        siguienteId++
    }

    fun eliminarJugador(id: Int) {
        _jugadores.removeAll { it.id == id }
    }

    fun editarJugador(jugadorEditado: Jugador) {
        val posicion = _jugadores.indexOfFirst { it.id == jugadorEditado.id }
        if (posicion != -1) {
            _jugadores[posicion] = jugadorEditado
        }
    }
}
