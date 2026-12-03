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
import com.hanung.handson.p7.db.AppDatabase
import com.hanung.handson.p7.db.DatabaseDriverFactory
import org.koin.compose.KoinApplication
import com.hanung.handson.p1.latihan.Handson1Screen as P1H1
import com.hanung.handson.p1.latihan.Handson2Screen as P1H2
import com.hanung.handson.p1.latihan.Handson3Screen as P1H3
import com.hanung.handson.p3.latihan.Handson1Screen as P3H1
import com.hanung.handson.p3.latihan.Handson2Screen as P3H2
import com.hanung.handson.p3.latihan.Handson3Screen as P3H3
import com.hanung.handson.p4.latihan.Handson1Screen as P4H1
import com.hanung.handson.p4.latihan.Handson2Screen as P4H2
import com.hanung.handson.p4.latihan.Handson3Screen as P4H3
import com.hanung.handson.p5.latihan.Handson1Screen as P5H1
import com.hanung.handson.p5.latihan.Handson2Screen as P5H2
import com.hanung.handson.p5.latihan.Handson3Screen as P5H3
import com.hanung.handson.p6.latihan.Handson1Screen as P6H1
import com.hanung.handson.p6.latihan.Handson2Screen as P6H2
import com.hanung.handson.p6.latihan.Handson3Screen as P6H3
import com.hanung.handson.p7.latihan.Handson1Screen as P7H1
import com.hanung.handson.p7.latihan.Handson2Screen as P7H2
import com.hanung.handson.p7.latihan.Handson3Screen as P7H3
import com.hanung.handson.p9.di.appModule as modulP9
import com.hanung.handson.p9.latihan.Handson1Screen as P9H1
import com.hanung.handson.p9.latihan.Handson2Screen as P9H2
import com.hanung.handson.p9.latihan.Handson3Screen as P9H3
import com.hanung.handson.p10.latihan.Handson1Screen as P10H1
import com.hanung.handson.p10.latihan.Handson2Screen as P10H2
import com.hanung.handson.p10.latihan.Handson3Screen as P10H3
import com.hanung.handson.p11.latihan.Handson1Screen as P11H1
import com.hanung.handson.p11.latihan.Handson2Screen as P11H2
import com.hanung.handson.p11.latihan.Handson3Screen as P11H3

class Latihan(val judul: String, val isi: @Composable () -> Unit)

val databaseP7 by lazy { AppDatabase(DatabaseDriverFactory().createDriver()) }

val semuaLatihan = listOf(
    Latihan("P1 - Platform Info") { P1H1() },
    Latihan("P1 - Counter") { P1H2() },
    Latihan("P1 - Profile Card") { P1H3() },
    Latihan("P3 - Profile Card") { P3H1() },
    Latihan("P3 - Login Form") { P3H2() },
    Latihan("P3 - Product List") { P3H3() },
    Latihan("P4 - Counter ViewModel") { P4H1() },
    Latihan("P4 - Registration Form") { P4H2() },
    Latihan("P4 - Todo App") { P4H3() },
    Latihan("P5 - NavHost Dasar") { P5H1() },
    Latihan("P5 - Passing Data") { P5H2() },
    Latihan("P5 - Bottom Navigation") { P5H3() },
    Latihan("P6 - Ktor Client") { P6H1() },
    Latihan("P6 - Repository") { P6H2() },
    Latihan("P6 - User List UI") { P6H3() },
    Latihan("P7 - Preferensi") { P7H1(databaseP7) },
    Latihan("P7 - Repository Catatan") { P7H2(databaseP7) },
    Latihan("P7 - Catatan Offline") { P7H3(databaseP7) },
    Latihan("P9 - Getar") { P9H1() },
    Latihan("P9 - Izin Kamera") { P9H2() },
    Latihan("P9 - Koin DI") { KoinApplication(application = { modules(modulP9) }) { P9H3() } },
    Latihan("P10 - Gemini Asli") { P10H1() },
    Latihan("P10 - Prompt Engineering") { P10H2() },
    Latihan("P10 - Chat AI") { P10H3() },
    Latihan("P11 - Unit Test Counter") { P11H1() },
    Latihan("P11 - Fake Clock") { P11H2() },
    Latihan("P11 - Koin Module Test") { P11H3() },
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
