package com.hanung.laporkampus

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextReplacement
import androidx.compose.ui.test.runComposeUiTest
import com.hanung.laporkampus.ui.form.FormLaporanUiState
import com.hanung.laporkampus.ui.form.IsiFormLaporan
import kotlin.test.Test

@OptIn(ExperimentalTestApi::class)
class FormLaporanUiTest {

    @Test
    fun tombolKirimMenyalaSetelahFormBenar() = runComposeUiTest {
        setContent {
            var state by remember { mutableStateOf(FormLaporanUiState()) }
            IsiFormLaporan(
                state = state,
                onUbahJudul = { state = state.copy(judul = it) },
                onUbahLokasi = { state = state.copy(lokasi = it) },
                onUbahDeskripsi = { state = state.copy(deskripsi = it) },
                onKirim = {},
                onKosongkan = {},
                onBatal = {},
            )
        }

        onNodeWithText("Kirim").assertIsNotEnabled()
        onNode(hasSetTextAction() and hasText("Judul")).performTextReplacement("AC")
        onNodeWithText("Judul minimal tiga huruf").assertExists()
        onNode(hasSetTextAction() and hasText("Judul")).performTextReplacement("AC rusak")
        onNode(hasSetTextAction() and hasText("Lokasi")).performTextReplacement("GKU 2")
        onNodeWithText("Kirim").assertIsEnabled()
    }
}
