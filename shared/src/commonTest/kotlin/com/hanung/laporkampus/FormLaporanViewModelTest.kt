package com.hanung.laporkampus

import com.hanung.laporkampus.data.DrafMemori
import com.hanung.laporkampus.palsu.RepositoriLaporanPalsu
import com.hanung.laporkampus.ui.form.FormLaporanViewModel
import com.hanung.laporkampus.ui.form.PESAN_TERKIRIM
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class FormLaporanViewModelTest {

    @BeforeTest
    fun siapkan() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
    }

    @AfterTest
    fun bersihkan() {
        Dispatchers.resetMain()
    }

    @Test
    fun kirimBerhasilMenyimpanLaporan() = runTest {
        val repositori = RepositoriLaporanPalsu()
        val viewModel = FormLaporanViewModel(repositori, DrafMemori())
        viewModel.ubahJudul("Lampu mati")
        viewModel.ubahLokasi("GKU 1")

        viewModel.kirim()

        assertEquals(PESAN_TERKIRIM, viewModel.state.value.pesan)
        assertTrue(viewModel.state.value.terkirim)
        assertEquals(1, repositori.tersimpan.value.size)
    }

    @Test
    fun kirimGagalMenampilkanPesanDanIsiTetap() = runTest {
        val repositori = RepositoriLaporanPalsu(gagal = true)
        val viewModel = FormLaporanViewModel(repositori, DrafMemori())
        viewModel.ubahJudul("Lampu mati")
        viewModel.ubahLokasi("GKU 1")

        viewModel.kirim()

        assertEquals("Tidak ada koneksi internet", viewModel.state.value.pesan)
        assertFalse(viewModel.state.value.terkirim)
        assertEquals("Lampu mati", viewModel.state.value.judul)
    }
}
