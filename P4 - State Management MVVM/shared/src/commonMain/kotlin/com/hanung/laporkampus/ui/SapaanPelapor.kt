package com.hanung.laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SapaanPelapor(nama: String, jumlahLaporan: Int, modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(16.dp)) {
        Text("Halo, $nama!", style = MaterialTheme.typography.titleLarge)
        Text("Kamu sudah mengirim $jumlahLaporan laporan.")
    }
}
