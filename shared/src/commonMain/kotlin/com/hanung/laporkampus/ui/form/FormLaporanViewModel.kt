package com.hanung.laporkampus.ui.form

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hanung.laporkampus.data.DrafLaporan
import com.hanung.laporkampus.data.PenyimpananDraf
import com.hanung.laporkampus.data.RepositoriLaporan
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
    private val repositori: RepositoriLaporan,
    private val draf: PenyimpananDraf,
) : ViewModel() {

    private val _state = MutableStateFlow(FormLaporanUiState())
    val state: StateFlow<FormLaporanUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            draf.ambil()?.let { tersimpan ->
                _state.update { it.copy(judul = tersimpan.judul, lokasi = tersimpan.lokasi, deskripsi = tersimpan.deskripsi) }
            }
        }
    }

    fun ubahJudul(nilai: String) = ubahDanSimpan { it.copy(judul = nilai) }

    fun ubahLokasi(nilai: String) = ubahDanSimpan { it.copy(lokasi = nilai) }

    fun ubahDeskripsi(nilai: String) = ubahDanSimpan { it.copy(deskripsi = nilai) }

    fun kosongkan() {
        _state.value = FormLaporanUiState()
        viewModelScope.launch { draf.hapus() }
    }

    private fun ubahDanSimpan(ubah: (FormLaporanUiState) -> FormLaporanUiState) {
        _state.update(ubah)
        val sekarang = _state.value
        viewModelScope.launch { draf.simpan(DrafLaporan(sekarang.judul, sekarang.lokasi, sekarang.deskripsi)) }
    }

    fun kirim() {
        val sekarang = _state.value
        if (!sekarang.bisaKirim) return
        _state.update { it.copy(sedangKirim = true, pesan = null) }
        viewModelScope.launch {
            try {
                repositori.kirim(
                    judul = sekarang.judul.trim(),
                    lokasi = sekarang.lokasi.trim(),
                    deskripsi = sekarang.deskripsi.trim(),
                )
                draf.hapus()
                _state.value = FormLaporanUiState(pesan = PESAN_TERKIRIM, terkirim = true)
            } catch (galat: Exception) {
                _state.update { it.copy(sedangKirim = false, pesan = pesanUntuk(galat)) }
            }
        }
    }
}

const val PESAN_TERKIRIM = "Laporan terkirim"
