package com.hanung.laporkampus

import com.hanung.laporkampus.ui.form.FormLaporanUiState
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class BisaKirimTest {

    @Test
    fun judulKurangDariTigaHurufTidakBisaKirim() {
        val state = FormLaporanUiState(judul = "AC", lokasi = "GKU 2")

        val hasil = state.bisaKirim

        assertFalse(hasil)
    }

    @Test
    fun lokasiHanyaSpasiTidakBisaKirim() {
        val state = FormLaporanUiState(judul = "Lampu mati", lokasi = "   ")

        val hasil = state.bisaKirim

        assertFalse(hasil)
    }

    @Test
    fun judulDanLokasiBenarBisaKirim() {
        val state = FormLaporanUiState(judul = "Lampu mati", lokasi = "GKU 1")

        val hasil = state.bisaKirim

        assertTrue(hasil)
    }

    @Test
    fun sedangKirimTidakBisaKirimLagi() {
        val state = FormLaporanUiState(judul = "Lampu mati", lokasi = "GKU 1", sedangKirim = true)

        val hasil = state.bisaKirim

        assertFalse(hasil)
    }
}
