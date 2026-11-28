package com.example.a4enraya

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class Tablero (
    val inicio: List<MutableList<Ficha?>> = List(7) { MutableList(6) { null } }
){
    var tablero by mutableStateOf(inicio)
    var ganador by mutableStateOf<Jugador?>(null)

    @Composable
    fun crearTablero(onColumnaClick: (Int) -> Unit) {
        Row (
            modifier = Modifier
                .clip(RoundedCornerShape(15.dp))
                .background(Color.Blue)
        ) {
            tablero.forEachIndexed { index, columna ->
                Column (
                    verticalArrangement = Arrangement.spacedBy(15.dp),
                    modifier = Modifier
                        .background(Color.Blue)
                        .padding(10.dp)
                        .clickable {
                            onColumnaClick(index)
                        }
                ) {
                    columna.forEach {
                        Card(
                            shape = CircleShape,
                            colors = CardDefaults.cardColors(it?.color ?: Color.White),
                            modifier = Modifier
                                .size(30.dp)
                        ) {
                        }
                    }
                }

            }
        }
    }

    fun reiniciar() {
        tablero = inicio
    }

    fun meterFicha(index: Int, jugador: Jugador): Int? {
        val nuevo = tablero.map { it.toMutableList() }

        for (i in nuevo[index].lastIndex downTo 0) {
            if (nuevo[index][i] == null) {
                nuevo[index][i] = jugador.ficha
                tablero = nuevo
                if (comprobarVictoria(index, i, jugador)) {
                    ganador = jugador
                }
                return i
            }
        }

        return null;
    }

    fun comprobarVictoria(columna: Int, fila: Int, jugador: Jugador): Boolean {
        // Comprobar Vertical
        if (comprobarVector(columna, fila, listOf(0,1), jugador) +
            comprobarVector(columna, fila, listOf(0,-1), jugador) >= 3) {
            return true
        }
        // Comprobar Horizontal
        if (comprobarVector(columna, fila, listOf(-1,0), jugador) +
            comprobarVector(columna, fila, listOf(1,0), jugador) >= 3) {
            return true
        }
        // Comprobar Diagonal Ascendente
        if (comprobarVector(columna, fila, listOf(-1,1), jugador) +
            comprobarVector(columna, fila, listOf(1,1), jugador) >= 3) {
            return true
        }
        // Comprobar Diagonal Descendente
        if (comprobarVector(columna, fila, listOf(-1,-1), jugador) +
            comprobarVector(columna, fila, listOf(1,1), jugador) >= 3) {
            return true
        }
        return false
    }

    fun comprobarVector(columna: Int, fila: Int, vector: List<Int>, jugador: Jugador): Int {
        val nuevaColumna = columna + vector[0]
        val nuevaFila = fila + vector[1]

        if (nuevaColumna < 0 || nuevaFila < 0 || nuevaColumna > 6 || nuevaFila > 5) {
            return 0
        }

        if (tablero[nuevaColumna][nuevaFila]?.color ==  jugador.ficha.color) {
            return (comprobarVector(nuevaColumna, nuevaFila, vector, jugador)) +1
        }
        else {
            return 0
        }
    }
}

@Preview ()
@Composable
fun ver(){
}
