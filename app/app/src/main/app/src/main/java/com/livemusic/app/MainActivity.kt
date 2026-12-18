
package com.livemusic.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Song(
    val title: String,
    val artist: String,
    val user: String,
    val priority: Boolean = false
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LiveMusicApp()
        }
    }
}

@Composable
fun LiveMusicApp() {
    val background = Color(0xFF10101A)
    val purple = Color(0xFF9147FF)
    val white = Color.White

    var title by remember { mutableStateOf("") }
    var artist by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("¡Bienvenido a LIVE MUSIC!") }

    val songs = remember { mutableStateListOf<Song>() }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            Text(
                "LIVE MUSIC",
                color = purple,
                fontSize = 30.sp,
                fontWeight = FontWeight.Black
            )

            Text(
                "TU MÚSICA, TU COMUNIDAD",
                color = white,
                fontSize = 12.sp
            )

            Spacer(Modifier.height(24.dp))

            Text(
                "SOLICITAR CANCIÓN",
                color = white,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = username,
                onValueChange = { username = it },
                label = { Text("Nombre del espectador") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Título de la canción") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = artist,
                onValueChange = { artist = it },
                label = { Text("Artista") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(Modifier.height(12.dp))

            Button(
                onClick = {
                    if (username.isNotBlank() &&
                        title.isNotBlank() &&
                        artist.isNotBlank()
                    ) {
                        val duplicate = songs.any {
                            it.title.equals(title.trim(), true) &&
                            it.artist.equals(artist.trim(), true)
                        }

                        if (duplicate) {
                            message = "Esta canción ya está en la lista."
                        } else {
                            songs.add(
                                Song(
                                    title.trim(),
                                    artist.trim(),
                                    username.trim()
                                )
                            )
                            title = ""
                            artist = ""
                            username = ""
                            message = "¡Canción agregada!"
                        }
                    } else {
                        message = "Completa todos los campos."
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = purple
                )
            ) {
                Text("AGREGAR CANCIÓN")
            }

            Text(
                message,
                color = Color(0xFFBCA5FF),
                modifier = Modifier.padding(vertical = 12.dp)
            )

            HorizontalDivider(color = Color.DarkGray)

            Spacer(Modifier.height(12.dp))

            Text(
                "LISTA DE ESPERA (${songs.size})",
                color = white,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                itemsIndexed(songs) { index, song ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFF242438)
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    "${index + 1}. ${song.title}",
                                    color = white,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    song.artist,
                                    color = Color.LightGray
                                )
                                Text(
                                    "Solicitada por: ${song.user}",
                                    color = Color(0xFFBCA5FF),
                                    fontSize = 12.sp
                                )
                            }

                            TextButton(
                                onClick = {
                                    songs.removeAt(index)
                                    message = "Canción eliminada."
                                }
                            ) {
                                Text("✕", color = Color.Red)
                            }
                        }
                    }
                }
            }

            Text(
                "LIVE MUSIC • VERSIÓN 1.0",
                color = Color.Gray,
                fontSize = 11.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }
}
