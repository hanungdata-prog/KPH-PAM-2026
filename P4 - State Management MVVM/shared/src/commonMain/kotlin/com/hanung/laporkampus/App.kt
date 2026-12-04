package com.hanung.laporkampus

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.hanung.laporkampus.data.penyimpananLaporan
import com.hanung.laporkampus.ui.LayarUtama
import com.hanung.laporkampus.ui.form.FormLaporanScreen
import com.hanung.laporkampus.ui.form.FormLaporanViewModel

@Composable
fun App() {
    MaterialTheme {
        var bukaForm by rememberSaveable { mutableStateOf(false) }
        val daftar by penyimpananLaporan.daftar.collectAsStateWithLifecycle()

        if (bukaForm) {
            val formViewModel = viewModel { FormLaporanViewModel(penyimpananLaporan) }
            Scaffold(modifier = Modifier.safeContentPadding()) { jarak ->
                FormLaporanScreen(
                    viewModel = formViewModel,
                    onBatal = { bukaForm = false },
                    modifier = Modifier.padding(jarak),
                )
            }
        } else {
            Scaffold(
                modifier = Modifier.safeContentPadding(),
                floatingActionButton = {
                    ExtendedFloatingActionButton(onClick = { bukaForm = true }) { Text("Buat Laporan") }
                },
            ) { jarak ->
                LayarUtama(
                    daftar = daftar,
                    onKlikLaporan = { println("Klik ${it.judul}") },
                    modifier = Modifier.padding(jarak),
                )
            }
        }
    }
}
