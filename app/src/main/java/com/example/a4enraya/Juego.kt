package com.example.a4enraya

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PaintingStyle.Companion.Stroke
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.w3c.dom.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.ui.text.font.FontWeight

class Juego {

    val jugador1 = Jugador("Jugador 1", Ficha (Color.Red))
    val jugador2 = Jugador("Jugador 2", Ficha (Color.Yellow))
    var jugadorActual by mutableStateOf(jugador1)

    var tablero = Tablero()

    @Composable
    fun empezar(){
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxSize()
        ) {
            Text(
                text = "4 en Raya",
                fontSize = 60.sp,
                fontWeight = FontWeight.Bold
            )

            Row(
                horizontalArrangement = if (jugadorActual == jugador1) {
                    Arrangement.Start
                } else {
                    Arrangement.End
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(30.dp)
            ) {
                Box(
                    modifier = Modifier
                        .width(150.dp)
                        .height(70.dp)
                        .clip(RoundedCornerShape(15.dp))
                        .background(Color.LightGray)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .fillMaxSize()
                    ) {
                        Icon(
                            imageVector = Icons.Default.AccountCircle,
                            contentDescription = "Jugador actual",
                            tint = if (jugadorActual == jugador1) {
                                jugador1.ficha.color
                            } else {
                                jugador2.ficha.color
                            },
                            modifier = Modifier
                                .size(50.dp)
                        )

                        Text(
                            text = jugadorActual.nombre,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (jugadorActual == jugador1) {
                                jugador1.ficha.color
                            } else {
                                jugador2.ficha.color
                            }
                        )
                    }

                }
            }


            if (tablero.ganador != null) {
                Text(
                    text = "Ganador: ${tablero.ganador?.nombre}",
                    fontSize = 30.sp,
                    color = tablero.ganador?.ficha?.color ?: Color.White
                )
            }

            tablero.crearTablero({index ->
                movimiento(index)
            })

            Button(
                onClick = { tablero.reiniciar() },
                modifier = Modifier
                    .padding(top = 60.dp)

            ) {
                Text(
                    text = "Juego Nuevo",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }

    fun movimiento(index: Int): Boolean {
        if (tablero.ganador != null) {
            return false
        }
        val fila = tablero.meterFicha(index, jugadorActual)
        if (fila != null) {
            if (tablero.comprobarVictoria(index, fila, jugadorActual)) {
                return true;
            }
            cambiarTurno()
        }
        return false
    }

    fun cambiarTurno() {
        if (jugadorActual == jugador1) {
            jugadorActual = jugador2
        } else {
            jugadorActual = jugador1
        }
    }
}

@Preview (showSystemUi = true)
@Composable
fun preview(){
    val juego = remember { Juego() }
    juego.empezar()
}