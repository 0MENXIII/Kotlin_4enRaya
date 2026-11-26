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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

data class Tablero (
    var tablero: List<MutableList<Ficha?>> = List(7) { MutableList(6) { null } }
){
    @Composable
    fun crearTablero() {
        Row (
            modifier = Modifier
                .clip(RoundedCornerShape(15.dp))
                .background(Color.Blue)
        ) {
            tablero.forEach {
                Column (
                    verticalArrangement = Arrangement.spacedBy(15.dp),
                    modifier = Modifier
                        .background(Color.Blue)
                        .padding(10.dp)
                        .clickable {

                        }
                ) {
                    it.forEach {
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
}

@Preview (showSystemUi = true)
@Composable
fun ver(){
    Tablero().crearTablero()
}
