package com.example.pmdm_practica3_equipoesports.data

import androidx.annotation.DrawableRes

/**
 * Modelo de datos de un jugador.
 * imagen es opcional: los jugadores iniciales tienen foto;
 * los que se dan de alta desde el formulario muestran un avatar con la inicial.
 */
data class Jugador(
    val id: Int,
    val nombre: String,
    val nickname: String,
    val rol: String,
    val edad: Int,
    val nivel: Int,
    @DrawableRes val imagen: Int? = null
)
