package com.hanung.laporkampus.ui.form

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun FormLaporan(modifier: Modifier = Modifier) {
    var judul by rememberSaveable { mutableStateOf("") }
    var lokasi by rememberSaveable { mutableStateOf("") }
    var deskripsi by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        KolomTeks("Judul", judul, { judul = it; println(it) })
        KolomTeks("Lokasi", lokasi, { lokasi = it })
        KolomTeks("Deskripsi", deskripsi, { deskripsi = it }, banyakBaris = true)
        OutlinedButton(onClick = {
            judul = ""
            lokasi = ""
            deskripsi = ""
        }) {
            Text("Kosongkan")
        }
    }
}

@Composable
fun TigaGayaState() {
    val gayaSatu = remember { mutableStateOf("") }
    var gayaDua by remember { mutableStateOf("") }
    val (gayaTiga, ubahGayaTiga) = remember { mutableStateOf("") }

    Column {
        KolomTeks("Gaya .value", gayaSatu.value, { gayaSatu.value = it })
        KolomTeks("Gaya by", gayaDua, { gayaDua = it })
        KolomTeks("Gaya destructuring", gayaTiga, ubahGayaTiga)
    }
}
