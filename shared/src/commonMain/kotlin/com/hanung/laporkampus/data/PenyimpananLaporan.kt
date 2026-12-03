package com.hanung.laporkampus.data

import com.hanung.laporkampus.model.Laporan
import com.hanung.laporkampus.model.StatusLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class PenyimpananLaporan(awal: List<Laporan> = emptyList()) {

    private val _daftar = MutableStateFlow(awal)
    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    fun ganti(daftarBaru: List<Laporan>) {
        _daftar.value = daftarBaru
    }

    fun tambahLaporan(laporan: Laporan) {
        _daftar.update { lama ->
            val idBaru = (lama.maxOfOrNull { it.id } ?: 0) + 1
            listOf(laporan.copy(id = idBaru)) + lama
        }
    }

    fun ubahStatus(id: Int, status: StatusLaporan) {
        _daftar.update { lama ->
            lama.map { if (it.id == id) it.copy(status = status) else it }
        }
    }
}

val penyimpananLaporan = PenyimpananLaporan()
