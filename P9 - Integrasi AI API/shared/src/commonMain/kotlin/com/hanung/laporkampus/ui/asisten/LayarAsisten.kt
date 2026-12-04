package com.hanung.laporkampus.ui.asisten

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hanung.laporkampus.ai.SaranLaporan
import com.hanung.laporkampus.ui.form.KolomTeks

@Composable
fun LayarAsisten(
    viewModel: AsistenViewModel,
    modifier: Modifier = Modifier,
    judulAwal: String = "",
    deskripsiAwal: String = "",
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    var judul by rememberSaveable { mutableStateOf(judulAwal) }
    var deskripsi by rememberSaveable { mutableStateOf(deskripsiAwal) }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Asisten Laporan", style = MaterialTheme.typography.titleLarge)
        Text("Asisten hanya menebak kategori dan urgensi. Keputusan tetap di tanganmu.")
        KolomTeks("Judul", judul, { judul = it })
        KolomTeks("Deskripsi", deskripsi, { deskripsi = it }, banyakBaris = true)
        Button(
            onClick = { viewModel.minta(judul, deskripsi) },
            enabled = state != AsistenUiState.Memuat,
        ) {
            Text("Minta saran")
        }
        when (val s = state) {
            AsistenUiState.Kosong -> Text("Tulis laporan lalu tekan Minta saran.")
            AsistenUiState.Memuat -> CircularProgressIndicator()
            is AsistenUiState.Saran -> KartuSaran(s.saran)
            is AsistenUiState.Gagal -> Text("Gagal: ${s.pesan}", color = MaterialTheme.colorScheme.error)
        }
    }
}

@Composable
fun KartuSaran(saran: SaranLaporan, modifier: Modifier = Modifier) {
    Card(modifier = modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text("Kategori: ${saran.kategori}", style = MaterialTheme.typography.titleMedium)
            Text("Urgensi: ${saran.urgensi}")
            Text(saran.alasan, style = MaterialTheme.typography.bodySmall)
        }
    }
}
