package com.hanung.laporkampus.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hanung.laporkampus.data.RepositoriLaporan
import com.hanung.laporkampus.model.Laporan
import com.hanung.laporkampus.model.StatusLaporan
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface DetailUiState {
    data object Memuat : DetailUiState
    data class Ditemukan(val laporan: Laporan) : DetailUiState
    data class TidakDitemukan(val id: Int) : DetailUiState
}

class DetailViewModel(
    private val id: Int,
    private val repositori: RepositoriLaporan,
) : ViewModel() {

    val state: StateFlow<DetailUiState> = repositori.pantauSatu(id)
        .map { laporan -> if (laporan == null) DetailUiState.TidakDitemukan(id) else DetailUiState.Ditemukan(laporan) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), DetailUiState.Memuat)

    fun ubahStatus(status: StatusLaporan) {
        viewModelScope.launch { repositori.ubahStatus(id, status) }
    }
}
