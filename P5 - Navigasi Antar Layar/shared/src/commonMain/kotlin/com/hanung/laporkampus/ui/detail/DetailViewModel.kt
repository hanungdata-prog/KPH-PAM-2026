package com.hanung.laporkampus.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hanung.laporkampus.data.PenyimpananLaporan
import com.hanung.laporkampus.model.Laporan
import com.hanung.laporkampus.model.StatusLaporan
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

sealed interface DetailUiState {
    data object Memuat : DetailUiState
    data class Ditemukan(val laporan: Laporan) : DetailUiState
    data class TidakDitemukan(val id: Int) : DetailUiState
}

class DetailViewModel(
    private val id: Int,
    private val penyimpanan: PenyimpananLaporan,
) : ViewModel() {

    val state: StateFlow<DetailUiState> = penyimpanan.daftar
        .map { daftar ->
            val laporan = daftar.find { it.id == id }
            if (laporan == null) DetailUiState.TidakDitemukan(id) else DetailUiState.Ditemukan(laporan)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), DetailUiState.Memuat)

    fun ubahStatus(status: StatusLaporan) = penyimpanan.ubahStatus(id, status)
}
