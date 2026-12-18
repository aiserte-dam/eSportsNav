package com.example.pmdm_practica3_equipoesports.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pmdm_practica3_equipoesports.R
import com.example.pmdm_practica3_equipoesports.data.Jugador
import com.example.pmdm_practica3_equipoesports.ui.theme.PMDMPractica3EquipoEsportsTheme

// ---------- PANTALLA 1: PLANTILLA DEL EQUIPO ----------
// Recibe los datos y comunica las acciones con lambdas (no conoce el ViewModel).
@Composable
fun PantallaPlantilla(
    jugadores: List<Jugador>,
    onAnadirClick: () -> Unit,
    onEliminar: (Int) -> Unit,          // recibe el id del jugador a borrar
    onEditar: (Jugador) -> Unit,
    modifier: Modifier = Modifier
) {
    // Estado solo de la interfaz: qué diálogo está abierto
    var jugadorAEliminar by remember { mutableStateOf<Jugador?>(null) }
    var jugadorAEditar by remember { mutableStateOf<Jugador?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "TEAM TITANS",
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        // Contador derivado del tamaño de la lista: se actualiza solo
        Text(
            text = "Integrantes: ${jugadores.size}",
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Button(
            onClick = onAnadirClick,             // abre la pantalla de alta
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Añadir jugador")
        }

        if (jugadores.isEmpty()) {
            Text(
                text = "La plantilla está vacía. Pulsa «Añadir jugador» para crear el primero.",
                modifier = Modifier.padding(top = 16.dp)
            )
        }

        // weight(1f): la lista ocupa el espacio restante y se desplaza
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(jugadores, key = { it.id }) { jugador ->
                TarjetaJugador(
                    jugador = jugador,
                    onEliminarClick = { jugadorAEliminar = jugador },
                    onEditarClick = { jugadorAEditar = jugador }
                )
            }
        }
    }

    // Diálogo de confirmación: existe solo mientras jugadorAEliminar no es null
    jugadorAEliminar?.let { jugador ->
        DialogoEliminar(
            jugador = jugador,
            onConfirmar = {
                onEliminar(jugador.id)
                jugadorAEliminar = null
            },
            onCancelar = { jugadorAEliminar = null }
        )
    }

    jugadorAEditar?.let { jugador ->
        DialogoEditar(
            jugador = jugador,
            onGuardar = { jugadorEditado ->
                onEditar(jugadorEditado)
                jugadorAEditar = null
            },
            onCancelar = { jugadorAEditar = null }
        )
    }
}

// ---------- TARJETA DE UN JUGADOR ----------
@Composable
fun TarjetaJugador(
    jugador: Jugador,
    onEliminarClick: () -> Unit,
    onEditarClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Box: apila la foto (o el avatar) y la chapa con el nivel
            Box {
                FotoJugador(jugador = jugador)
                Text(
                    text = "${jugador.nivel}",
                    color = Color.White,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary)
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                )
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 16.dp)
            ) {
                Text(text = jugador.nickname, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text(text = jugador.nombre, fontSize = 15.sp)
                Text(text = jugador.rol, fontSize = 14.sp, color = MaterialTheme.colorScheme.primary)
                Text(text = "${jugador.edad} años · Nivel: ${jugador.nivel}", fontSize = 14.sp)
            }

            Column {
                TextButton(onClick = onEditarClick) {
                    Text("Editar")
                }
                TextButton(onClick = onEliminarClick) {
                    Text("Eliminar", color = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}

// ---------- FOTO O AVATAR ----------
@Composable
fun FotoJugador(jugador: Jugador, modifier: Modifier = Modifier) {
    val imagen = jugador.imagen   // variable local: así Kotlin permite el smart cast
    if (imagen != null) {
        Image(
            painter = painterResource(id = imagen),
            contentDescription = "Foto de ${jugador.nickname}",
            contentScale = ContentScale.Crop,
            modifier = modifier
                .size(64.dp)
                .clip(CircleShape)
        )
    } else {
        Box(
            modifier = modifier
                .size(64.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primary),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = jugador.nombre.take(1),
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

// ---------- DIÁLOGO DE CONFIRMACIÓN ----------
@Composable
fun DialogoEliminar(
    jugador: Jugador,
    onConfirmar: () -> Unit,
    onCancelar: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onCancelar,
        title = { Text("Eliminar jugador") },
        text = { Text("¿Estás seguro de que deseas eliminar a ${jugador.nickname}?") },
        confirmButton = {
            TextButton(onClick = onConfirmar) {
                Text("Eliminar", color = MaterialTheme.colorScheme.error)
            }
        },
        dismissButton = {
            TextButton(onClick = onCancelar) { Text("Cancelar") }
        }
    )
}

// ---------- DIÁLOGO DE EDICIÓN ----------
@Composable
fun DialogoEditar(
    jugador: Jugador,
    onGuardar: (Jugador) -> Unit,
    onCancelar: () -> Unit
) {
    var nombre by remember { mutableStateOf(jugador.nombre) }
    var nickname by remember { mutableStateOf(jugador.nickname) }
    var rol by remember { mutableStateOf(jugador.rol) }
    var edad by remember { mutableStateOf(jugador.edad.toString()) }
    var nivel by remember { mutableStateOf(jugador.nivel.toString()) }
    var mensajeError by remember { mutableStateOf<String?>(null) }

    AlertDialog(
        onDismissRequest = onCancelar,
        title = { Text("Editar jugador") },
        text = {
            Column {
                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it; mensajeError = null },
                    label = { Text("Nombre") },
                    singleLine = true
                )
                OutlinedTextField(
                    value = nickname,
                    onValueChange = { nickname = it; mensajeError = null },
                    label = { Text("Nickname") },
                    singleLine = true
                )
                OutlinedTextField(
                    value = rol,
                    onValueChange = { rol = it; mensajeError = null },
                    label = { Text("Rol") },
                    singleLine = true
                )
                OutlinedTextField(
                    value = edad,
                    onValueChange = { edad = it; mensajeError = null },
                    label = { Text("Edad") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )
                OutlinedTextField(
                    value = nivel,
                    onValueChange = { nivel = it; mensajeError = null },
                    label = { Text("Nivel") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )
                mensajeError?.let { error ->
                    Text(text = error, color = MaterialTheme.colorScheme.error)
                }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                val error = validarJugador(nombre, nickname, rol, edad, nivel)
                if (error != null) {
                    mensajeError = error
                } else {
                    // copy() conserva el id y la foto
                    onGuardar(
                        jugador.copy(
                            nombre = nombre.trim(),
                            nickname = nickname.trim(),
                            rol = rol.trim(),
                            edad = edad.trim().toInt(),
                            nivel = nivel.trim().toInt()
                        )
                    )
                }
            }) {
                Text("Guardar")
            }
        },
        dismissButton = {
            TextButton(onClick = onCancelar) { Text("Cancelar") }
        }
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PantallaPlantillaPreview() {
    PMDMPractica3EquipoEsportsTheme {
        PantallaPlantilla(
            jugadores = listOf(
                Jugador(1, "Alexia Putellas", "La Reina", "Centrocampista", 21, 87, R.drawable.foto1),
                Jugador(5, "Laia Aleixandri", "Laia", "Defensa", 24, 80)
            ),
            onAnadirClick = {},
            onEliminar = {},
            onEditar = {}
        )
    }
}
