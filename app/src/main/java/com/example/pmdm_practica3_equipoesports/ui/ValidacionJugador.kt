package com.example.pmdm_practica3_equipoesports.ui

/**
 * Valida los datos del formulario (alta y edición).
 * Devuelve el mensaje del PRIMER campo que hay que corregir, o null si todo es correcto.
 */
fun validarJugador(
    nombre: String,
    nickname: String,
    rol: String,
    edad: String,
    nivel: String
): String? {
    if (nombre.isBlank()) return "Falta el nombre"
    if (nickname.isBlank()) return "Falta el nickname"
    if (rol.isBlank()) return "Falta el rol"

    // toIntOrNull(): "abc", "21.5" o "" -> null (no cierra la app)
    val edadNumero = edad.trim().toIntOrNull()
    if (edadNumero == null || edadNumero !in 1..99) {
        return "Edad: escribe un número entero entre 1 y 99"
    }

    val nivelNumero = nivel.trim().toIntOrNull()
    if (nivelNumero == null || nivelNumero !in 0..100) {
        return "Nivel: escribe un número entero entre 0 y 100"
    }

    return null   // sin errores
}
