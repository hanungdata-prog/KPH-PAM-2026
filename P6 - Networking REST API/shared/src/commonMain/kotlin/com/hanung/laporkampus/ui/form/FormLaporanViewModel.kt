package com.hanung.laporkampus.ui.form

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hanung.laporkampus.data.PenyimpananLaporan
import com.hanung.laporkampus.data.SumberLaporan
import com.hanung.laporkampus.data.jaringan.pesanUntuk
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
    val sedangKirim: Boolean = false,
    val pesan: String? = null,
    val terkirim: Boolean = false,
) {
    val judulValid: Boolean get() = judul.trim().length >= 3
    val bisaKirim: Boolean get() = judulValid && lokasi.isNotBlank() && !sedangKirim
    val pesanGalatJudul: String?
        get() = if (judul.isNotEmpty() && !judulValid) "Judul minimal tiga huruf" else null
}

class FormLaporanViewModel(
    private val sumber: SumberLaporan,
    private val penyimpanan: PenyimpananLaporan,
) : ViewModel() {

    private val _state = MutableStateFlow(FormLaporanUiState())
    val state: StateFlow<FormLaporanUiState> = _state.asStateFlow()

    fun ubahJudul(nilai: String) = _state.update { it.copy(judul = nilai) }

    fun ubahLokasi(nilai: String) = _state.update { it.copy(lokasi = nilai) }

    fun ubahDeskripsi(nilai: String) = _state.update { it.copy(deskripsi = nilai) }

    fun kosongkan() = _state.update { FormLaporanUiState() }

    fun kirim() {
        val sekarang = _state.value
        if (!sekarang.bisaKirim) return
        _state.update { it.copy(sedangKirim = true, pesan = null) }
        viewModelScope.launch {
            try {
                val laporan = sumber.kirim(
                    judul = sekarang.judul.trim(),
                    lokasi = sekarang.lokasi.trim(),
                    deskripsi = sekarang.deskripsi.trim(),
                )
                penyimpanan.tambahLaporan(laporan)
                _state.value = FormLaporanUiState(pesan = PESAN_TERKIRIM, terkirim = true)
            } catch (galat: Exception) {
                _state.update { it.copy(sedangKirim = false, pesan = pesanUntuk(galat)) }
            }
        }
    }
}

const val PESAN_TERKIRIM = "Laporan terkirim"
