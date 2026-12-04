package com.hanung.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.hanung.laporkampus.model.Laporan

@Composable
fun LayarDaftar(
    daftar: List<Laporan>,
    susunan: Arrangement.Vertical = Arrangement.spacedBy(12.dp),
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = susunan,
    ) {
        Text("Daftar Laporan")
        daftar.forEach { laporan ->
            KartuLaporan(laporan = laporan, ringkas = true)
        }
    }
}
