package com.hanung.laporkampus.ui.form

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun FormLaporanScreen(
    viewModel: FormLaporanViewModel,
    onBatal: () -> Unit,
    selesai: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(state.terkirim) {
        if (state.terkirim && state.pesan == PESAN_TERKIRIM) selesai()
    }
    IsiFormLaporan(
        state = state,
        onUbahJudul = viewModel::ubahJudul,
        onUbahLokasi = viewModel::ubahLokasi,
        onUbahDeskripsi = viewModel::ubahDeskripsi,
        onKirim = viewModel::kirim,
        onKosongkan = viewModel::kosongkan,
        onBatal = onBatal,
        modifier = modifier,
    )
}

@Composable
fun IsiFormLaporan(
    state: FormLaporanUiState,
    onUbahJudul: (String) -> Unit,
    onUbahLokasi: (String) -> Unit,
    onUbahDeskripsi: (String) -> Unit,
    onKirim: () -> Unit,
    onKosongkan: () -> Unit,
    onBatal: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text("Buat Laporan", style = MaterialTheme.typography.titleLarge)
        KolomTeks("Judul", state.judul, onUbahJudul, pesanGalat = state.pesanGalatJudul)
        KolomTeks("Lokasi", state.lokasi, onUbahLokasi)
        KolomTeks("Deskripsi", state.deskripsi, onUbahDeskripsi, banyakBaris = true)
        state.pesan?.let { Text(it, color = MaterialTheme.colorScheme.primary) }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = onKirim, enabled = state.bisaKirim) { Text("Kirim") }
            OutlinedButton(onClick = onKosongkan) { Text("Kosongkan") }
            TextButton(onClick = onBatal) { Text("Batal") }
        }
    }
}
