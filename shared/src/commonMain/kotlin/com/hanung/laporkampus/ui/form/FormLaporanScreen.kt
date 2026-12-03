package com.hanung.laporkampus.ui.form

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hanung.laporkampus.platform.Pemberitahu
import com.hanung.laporkampus.platform.PemberitahuGetar
import com.hanung.laporkampus.platform.TombolFoto

@Composable
fun FormLaporanScreen(
    viewModel: FormLaporanViewModel,
    onBatal: () -> Unit,
    selesai: () -> Unit,
    modifier: Modifier = Modifier,
    pemberitahu: Pemberitahu = PemberitahuGetar(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    var foto by remember { mutableStateOf<ImageBitmap?>(null) }
    LaunchedEffect(state.terkirim) {
        if (state.terkirim && state.pesan == PESAN_TERKIRIM) {
            pemberitahu.beritahu(PESAN_TERKIRIM)
            selesai()
        }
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
        lampiran = {
            TombolFoto(onFotoDiambil = { foto = it })
            foto?.let {
                Image(
                    bitmap = it,
                    contentDescription = "Foto bukti kerusakan",
                    modifier = Modifier.fillMaxWidth().height(160.dp),
                )
            }
        },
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
    lampiran: @Composable () -> Unit = {},
) {
    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text("Buat Laporan", style = MaterialTheme.typography.titleLarge)
        KolomTeks("Judul", state.judul, onUbahJudul, pesanGalat = state.pesanGalatJudul)
        KolomTeks("Lokasi", state.lokasi, onUbahLokasi)
        KolomTeks("Deskripsi", state.deskripsi, onUbahDeskripsi, banyakBaris = true)
        lampiran()
        state.pesan?.let { Text(it, color = MaterialTheme.colorScheme.primary) }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = onKirim, enabled = state.bisaKirim) { Text("Kirim") }
            OutlinedButton(onClick = onKosongkan) { Text("Kosongkan") }
            TextButton(onClick = onBatal) { Text("Batal") }
        }
    }
}
