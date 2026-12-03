package com.hanung.laporkampus

import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.hanung.laporkampus.data.buatContohLaporan
import com.hanung.laporkampus.ui.LayarUtama

@Composable
fun App() {
    MaterialTheme {
        Surface(modifier = Modifier.safeContentPadding()) {
            val daftar = remember { buatContohLaporan(200) }
            LayarUtama(daftar = daftar, onKlikLaporan = { println("Klik ${it.judul}") })
        }
    }
}
