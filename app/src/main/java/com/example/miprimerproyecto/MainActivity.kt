package com.example.miprimerproyecto

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
        MainScreen()
        }
    }
}

@Composable
fun UserCard(nombre: String, descripcion: String, imagen: Int, onFollowClick: ()-> Unit){
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        modifier = Modifier.padding(16.dp).fillMaxWidth()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(16.dp)
        ) {
            // Imagen de perfil
            Image(
                painter = painterResource(id = imagen),
                contentDescription = "Foto de Perfil de $nombre",
                modifier = Modifier.size(78.dp).clip(CircleShape)
            )
            Spacer(modifier = Modifier.width(18.dp))

            // Texto (nombre y la descripción
            Column (
                modifier = Modifier.weight(1f) //Ocupa todo el espacio disponible
            ) {
                Text(
                    text = nombre,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = descripcion,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            // Agrega el botón
            Button(
                onClick = onFollowClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Red, // Fondo rojo
                    contentColor = Color.White  // Texto blanco
                )
            ) {
                Text("Seguir")
            }
        }
    }
}

@Composable
fun MainScreen(){
    Column {
        UserCard(
            nombre = "Hollow Knight",
            descripcion = "Hollow Knight",
            //imagen = R.drawable.ic_launcher_foreground,
            imagen = R.drawable.hollow,
            onFollowClick = { /*  acción a seguir */  }
        )

        UserCard(
            nombre = "Hornet",
            descripcion = "Hollow Knight: Silk Song",
            //imagen = R.drawable.ic_launcher_foreground,
            imagen = R.drawable.hornet,
            onFollowClick = { /*  acción a seguir */  }
        )
    }

}

// Mostrar diseño en tiempo de desarrollo
@Preview(showBackground = true)
@Composable
fun PreviewMainScreen(){
    MainScreen()
}

