package com.hanung.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.hanung.laporkampus.model.Laporan
import com.hanung.laporkampus.model.StatusLaporan

fun laporanAktif(daftar: List<Laporan>): List<Laporan> =
    daftar
        .filter { it.status != StatusLaporan.Selesai }
        .sortedByDescending { it.waktu }

@Composable
fun LayarUtama(
    daftar: List<Laporan>,
    onKlikLaporan: (Laporan) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            SapaanPelapor(nama = "Hanung", jumlahLaporan = daftar.size)
        }
        items(laporanAktif(daftar), key = { it.id }) { laporan ->
            KartuLaporan(laporan = laporan, onKlik = { onKlikLaporan(laporan) })
        }
    }
}
