package com.hanung.handson.p6.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
data class RemoteUser(
    val id: Int,
    val name: String,
    val email: String
)

val client: HttpClient = HttpClient {
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
}

suspend fun fetchUsers(): List<RemoteUser> =
    client.get("https://jsonplaceholder.typicode.com/users").body()

@Composable
fun Handson1Screen() {
    val scope = rememberCoroutineScope()
    var hasil by remember { mutableStateOf("Tekan tombol untuk ambil data") }
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 1: Ktor Client Dasar & GET Request")
        Button(onClick = {
            scope.launch {
                hasil = try {
                    val users = fetchUsers()
                    "Dapat ${users.size} user, pertama: ${users.first().name}"
                } catch (e: Exception) {
                    "Gagal: ${e.message}"
                }
            }
        }) { Text("Ambil User") }
        Text(hasil)
    }
}
