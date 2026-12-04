package com.lab.practicacompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    PantallaPerfil()
                }
            }
        }
    }
}

@Composable
fun Saludo(nombre: String) {
    Text(text = "Hola, $nombre")
}

@Composable
fun TextoEstilizado() {
    Text(
        text = "Mi primera app con Compose",
        fontSize = 28.sp,
        fontWeight = FontWeight.Bold,
        fontStyle = FontStyle.Italic,
        color = Color(0xFF6200EE)
    )
}

@Composable
fun Distribucion() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Elemento 1")
        Text("Elemento 2")

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("A")
            Text("B")
            Text("C")
        }

        Box(contentAlignment = Alignment.Center) {
            Text("Fondo", fontSize = 40.sp)
            Text("Frente")
        }
    }
}

@Composable
fun ConModifier() {
    Text(
        text = "Texto con fondo",
        modifier = Modifier
            .background(Color.LightGray)
            .padding(16.dp)
            .padding(12.dp)
    )
}

@Composable
fun Contador() {
    var cuenta by remember { mutableStateOf(0) }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Has pulsado $cuenta veces", fontSize = 20.sp)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { cuenta++ }) {
                Text("Pulsar")
            }
            Button(onClick = { cuenta = 0 }) {
                Text("Reiniciar")
            }
        }
    }
}

@Composable
fun FormularioNombre() {
    var nombre by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Escribe tu nombre") }
        )
        if (nombre.isNotBlank()) {
            Text("Hola, $nombre", modifier = Modifier.padding(top = 8.dp))
        }
    }
}

@Composable
fun FotoPerfil() {
    Image(
        painter = painterResource(id = R.drawable.perfil),
        contentDescription = "Foto de perfil",
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .size(120.dp)
            .clip(CircleShape)
    )
}

@Composable
fun TarjetaInfo(titulo: String, descripcion: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(titulo, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text(descripcion)
        }
    }
}

@Composable
fun ListaMaterias(modifier: Modifier = Modifier) {
    val materias = listOf(
        "Programación", "Bases de datos", "Redes", "Matemáticas", "Inglés",
        "Desarrollo Móvil", "Sistemas Operativos", "Ingeniería de Software",
        "Inteligencia Artificial", "Seguridad Informática"
    )

    LazyColumn(modifier = modifier.fillMaxWidth()) {
        items(materias) { materia ->
            TarjetaInfo(titulo = materia, descripcion = "Materia del semestre")
        }
    }
}

@Composable
fun PantallaPerfil() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        FotoPerfil()
        Text(
            text = "Daniela Flo",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0D6EFD)
        )
        FormularioNombre()
        Contador() // Si quieres, cambia "Pulsar" por "Me gusta" arriba en Contador()
        ListaMaterias(modifier = Modifier.weight(1f))
    }
}

@Preview(showBackground = true)
@Composable
fun VistaPrevia() {
    MaterialTheme {
        PantallaPerfil()
    }
}