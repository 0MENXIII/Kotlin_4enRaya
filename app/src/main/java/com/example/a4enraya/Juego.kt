package com.example.a4enraya

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PaintingStyle.Companion.Stroke
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.w3c.dom.Text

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

            Row(

            ) {
                if (jugadorActual == jugador1) {
                    Card() {
                        Text
                    }
                }
            }


            if (tablero.ganador != null) {
                Text(
                    text = "Ganador: ${tablero.ganador?.nombre}",
                    fontSize = 30.sp,
                    color = tablero.ganador?.ficha?.color ?: Color.White,
                    style = TextStyle(
                        drawStyle = Stroke(3.0f)
                    )
                )
            }

            tablero.crearTablero({index ->
                movimiento(index)
            })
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