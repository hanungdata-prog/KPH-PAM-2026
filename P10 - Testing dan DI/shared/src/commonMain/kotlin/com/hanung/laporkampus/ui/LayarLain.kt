package com.hanung.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.hanung.laporkampus.NIM_SAYA
import com.hanung.laporkampus.Sapaan
import com.hanung.laporkampus.model.Laporan
import com.hanung.laporkampus.model.StatusLaporan

@Composable
fun LayarRiwayat(daftar: List<Laporan>, onKlikLaporan: (Laporan) -> Unit, modifier: Modifier = Modifier) {
    val selesai = daftar.filter { it.status == StatusLaporan.Selesai }.sortedByDescending { it.waktu }
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item { Text("Laporan yang sudah selesai", style = MaterialTheme.typography.titleLarge) }
        items(selesai, key = { it.id }) { laporan ->
            KartuLaporan(laporan = laporan, ringkas = true, onKlik = { onKlikLaporan(laporan) })
        }
    }
}

@Composable
fun LayarProfil(modifier: Modifier = Modifier) {
    val sapaan = remember { Sapaan() }
    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(sapaan.sapa(), style = MaterialTheme.typography.headlineSmall)
        Text("NIM $NIM_SAYA")
        Text(sapaan.infoPlatform())
    }
}
