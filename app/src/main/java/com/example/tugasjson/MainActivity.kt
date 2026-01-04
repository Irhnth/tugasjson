package com.example.tugasjson // Sesuaikan dengan package name kamu

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

// 1. Model Data dengan Anotasi Serializable
@Serializable
data class Mahasiswa(
    val id: Int,
    val nama: String,
    val jurusan: String,
    val email: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 2. Simulasi Data JSON Mentah
        val jsonString = """
            [
                {
                    "id": 1,
                    "nama": "Andi Saputra",
                    "jurusan": "Teknik Informatika",
                    "email": "andi@example.com"
                },
                {
                    "id": 2,
                    "nama": "Siti Aminah",
                    "jurusan": "Sistem Informasi",
                    "email": "siti@example.com"
                },
                {
                    "id": 3,
                    "nama": "Budi Santoso",
                    "jurusan": "Ilmu Komputer",
                    "email": "budi@example.com"
                }
            ]
        """.trimIndent()

        // 3. Proses Parsing (Decode) JSON String menjadi List<Mahasiswa>

        val jsonHandler = Json { ignoreUnknownKeys = true }
        val dataMahasiswa = jsonHandler.decodeFromString<List<Mahasiswa>>(jsonString)

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    JsonListScreen(users = dataMahasiswa)
                }
            }
        }
    }
}

// 4. Tampilan UI (Jetpack Compose)
@Composable
fun JsonListScreen(users: List<Mahasiswa>) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = "Daftar Mahasiswa (JSON)",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(users) { mahasiswa ->
                UserCard(mahasiswa)
            }
        }
    }
}

@Composable
fun UserCard(mahasiswa: Mahasiswa) {
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF0F4F8)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = mahasiswa.nama,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = Color.Black
            )
            Text(
                text = "Jurusan: ${mahasiswa.jurusan}",
                fontSize = 14.sp,
                color = Color.Gray
            )
            Text(
                text = "Email: ${mahasiswa.email}",
                fontSize = 14.sp,
                color = Color.DarkGray
            )p
        }
    }
}