package com.hanung.laporkampus.ui.daftar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hanung.laporkampus.data.PenyimpananLaporan
import com.hanung.laporkampus.data.SumberLaporan
import com.hanung.laporkampus.data.jaringan.pesanUntuk
import com.hanung.laporkampus.model.Laporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface DaftarUiState {
    data object Memuat : DaftarUiState
    data object Kosong : DaftarUiState
    data class Berhasil(val daftar: List<Laporan>) : DaftarUiState
    data class Error(val pesan: String) : DaftarUiState
}

private sealed interface StatusMuat {
    data object Memuat : StatusMuat
    data object Selesai : StatusMuat
    data class Gagal(val pesan: String) : StatusMuat
}

class DaftarViewModel(
    private val sumber: SumberLaporan,
    private val penyimpanan: PenyimpananLaporan,
) : ViewModel() {

    private val statusMuat = MutableStateFlow<StatusMuat>(StatusMuat.Memuat)

    val state: StateFlow<DaftarUiState> = combine(statusMuat, penyimpanan.daftar) { status, daftar ->
        when (status) {
            StatusMuat.Memuat -> DaftarUiState.Memuat
            is StatusMuat.Gagal -> DaftarUiState.Error(status.pesan)
            StatusMuat.Selesai -> if (daftar.isEmpty()) DaftarUiState.Kosong else DaftarUiState.Berhasil(daftar)
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), DaftarUiState.Memuat)

    init {
        muat()
    }

    fun muat() {
        viewModelScope.launch {
            statusMuat.value = StatusMuat.Memuat
            try {
                penyimpanan.ganti(sumber.ambilSemua())
                statusMuat.value = StatusMuat.Selesai
            } catch (galat: Exception) {
                statusMuat.value = StatusMuat.Gagal(pesanUntuk(galat))
            }
        }
    }
}
