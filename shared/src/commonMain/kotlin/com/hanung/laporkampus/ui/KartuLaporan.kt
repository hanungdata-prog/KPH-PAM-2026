package com.hanung.laporkampus.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.hanung.laporkampus.model.Laporan

@Composable
fun KartuLaporan(
    laporan: Laporan,
    modifier: Modifier = Modifier,
    ringkas: Boolean = false,
    onKlik: () -> Unit = {},
) {
    Card(modifier = modifier.fillMaxWidth().clickable { onKlik() }) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = laporan.judul,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f),
                )
                LabelStatus(laporan.status)
            }
            BarisLokasi(lokasi = laporan.lokasi, waktu = formatWaktu(laporan.waktu))
            if (!ringkas) {
                Text(laporan.deskripsi, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

fun formatWaktu(waktu: Long): String {
    val menit = (waktu / 60_000) % 60
    val jam = (waktu / 3_600_000) % 24
    return "${jam.toString().padStart(2, '0')}.${menit.toString().padStart(2, '0')}"
}
