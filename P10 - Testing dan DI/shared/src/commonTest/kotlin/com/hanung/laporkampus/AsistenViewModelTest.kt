package com.hanung.laporkampus

import com.hanung.laporkampus.ai.AsistenGagal
import com.hanung.laporkampus.ai.AsistenPalsu
import com.hanung.laporkampus.ui.asisten.AsistenUiState
import com.hanung.laporkampus.ui.asisten.AsistenViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

@OptIn(ExperimentalCoroutinesApi::class)
class AsistenViewModelTest {

    @AfterTest
    fun bersihkan() {
        Dispatchers.resetMain()
    }

    @Test
    fun awalnyaKosong() {
        val viewModel = AsistenViewModel(AsistenPalsu())

        val state = viewModel.state.value

        assertEquals(AsistenUiState.Kosong, state)
    }

    @Test
    fun berhasilMenampilkanSaran() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        val viewModel = AsistenViewModel(AsistenPalsu())

        viewModel.minta("Lampu kelas mati", "Lampu depan tidak menyala")
        advanceUntilIdle()

        val state = assertIs<AsistenUiState.Saran>(viewModel.state.value)
        assertEquals("Listrik", state.saran.kategori)
    }

    @Test
    fun gagalMenampilkanGagal() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        val viewModel = AsistenViewModel(AsistenGagal())

        viewModel.minta("Lampu kelas mati", "Lampu depan tidak menyala")
        advanceUntilIdle()

        val state = assertIs<AsistenUiState.Gagal>(viewModel.state.value)
        assertEquals("Asisten sedang tidak tersedia", state.pesan)
    }
}
