package com.hanung.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.hanung.laporkampus.model.Laporan
import com.hanung.laporkampus.model.StatusLaporan
import com.hanung.laporkampus.ui.daftar.DaftarUiState

fun laporanAktif(daftar: List<Laporan>): List<Laporan> =
    daftar
        .filter { it.status != StatusLaporan.Selesai }
        .sortedByDescending { it.waktu }

@Composable
fun LayarUtama(
    state: DaftarUiState,
    onKlikLaporan: (Laporan) -> Unit,
    onCobaLagi: () -> Unit,
    modifier: Modifier = Modifier,
) {
    when (state) {
        DaftarUiState.Memuat -> PesanTengah(modifier) { CircularProgressIndicator() }
        DaftarUiState.Kosong -> PesanTengah(modifier) { Text("Belum ada laporan.") }
        is DaftarUiState.Error -> PesanTengah(modifier) {
            Text(state.pesan)
            Button(onClick = onCobaLagi) { Text("Coba lagi") }
        }
        is DaftarUiState.Berhasil -> DaftarLaporan(state.daftar, onKlikLaporan, modifier, state.pesanOffline)
    }
}

@Composable
fun DaftarLaporan(
    daftar: List<Laporan>,
    onKlikLaporan: (Laporan) -> Unit,
    modifier: Modifier = Modifier,
    pesanOffline: String? = null,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            SapaanPelapor(nama = "Hanung", jumlahLaporan = daftar.size)
        }
        if (pesanOffline != null) {
            item {
                Text("Mode offline: $pesanOffline. Menampilkan data terakhir.", color = MaterialTheme.colorScheme.error)
            }
        }
        items(laporanAktif(daftar), key = { it.id }) { laporan ->
            KartuLaporan(laporan = laporan, onKlik = { onKlikLaporan(laporan) })
        }
    }
}

@Composable
fun PesanTengah(modifier: Modifier = Modifier, isi: @Composable () -> Unit) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        isi()
    }
}
