package com.hanung.laporkampus.ui.form

import androidx.lifecycle.ViewModel
import com.hanung.laporkampus.data.PenyimpananLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.time.Clock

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
        penyimpanan.tambah(
            judul = sekarang.judul.trim(),
            lokasi = sekarang.lokasi.trim(),
            deskripsi = sekarang.deskripsi.trim(),
            waktu = Clock.System.now().toEpochMilliseconds(),
        )
        _state.value = FormLaporanUiState(pesan = "Laporan terkirim", terkirim = true)
    }
}
