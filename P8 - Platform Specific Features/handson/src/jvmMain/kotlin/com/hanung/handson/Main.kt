package com.hanung.handson

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import org.koin.compose.KoinApplication
import com.hanung.handson.p9.di.appModule as modulP9
import com.hanung.handson.p9.latihan.Handson1Screen as P9H1
import com.hanung.handson.p9.latihan.Handson2Screen as P9H2
import com.hanung.handson.p9.latihan.Handson3Screen as P9H3

class Latihan(val judul: String, val isi: @Composable () -> Unit)


val semuaLatihan = listOf(
    Latihan("P8 - Getar") { P9H1() },
    Latihan("P8 - Izin Kamera") { P9H2() },
    Latihan("P8 - Koin DI") { KoinApplication(application = { modules(modulP9) }) { P9H3() } },
)

@Composable
fun MenuHandson() {
    var dipilih by remember { mutableStateOf<Latihan?>(null) }
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            val latihan = dipilih
            if (latihan == null) {
                Column(
                    modifier = Modifier.padding(16.dp).verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text("Hands-on PAM", style = MaterialTheme.typography.headlineSmall)
                    semuaLatihan.forEach { item ->
                        Button(onClick = { dipilih = item }) { Text(item.judul) }
                    }
                }
            } else {
                Column(modifier = Modifier.padding(16.dp)) {
                    Button(onClick = { dipilih = null }) { Text("< Kembali ke Menu") }
                    Box(modifier = Modifier.weight(1f)) { latihan.isi() }
                }
            }
        }
    }
}

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "Hands-on PAM") {
        MenuHandson()
    }
}
