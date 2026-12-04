package com.hanung.laporkampus.ui.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hanung.laporkampus.model.StatusLaporan
import com.hanung.laporkampus.ui.BarisLokasi
import com.hanung.laporkampus.ui.FotoLaporan
import com.hanung.laporkampus.ui.formatWaktu

@Composable
fun LayarDetail(
    viewModel: DetailViewModel,
    onKembali: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        TextButton(onClick = onKembali) { Text("Kembali") }
        when (val s = state) {
            DetailUiState.Memuat -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            is DetailUiState.TidakDitemukan -> Text("Laporan #${s.id} tidak ditemukan.")
            is DetailUiState.Ditemukan -> Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                FotoLaporan(s.laporan.status)
                Text(s.laporan.judul, style = MaterialTheme.typography.headlineSmall)
                BarisLokasi(s.laporan.lokasi, formatWaktu(s.laporan.waktu))
                Text(s.laporan.deskripsi)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = { viewModel.ubahStatus(StatusLaporan.Diproses) }) { Text("Proses") }
                    OutlinedButton(onClick = { viewModel.ubahStatus(StatusLaporan.Selesai) }) { Text("Selesai") }
                }
            }
        }
    }
}
