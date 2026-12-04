package com.hanung.laporkampus.data

import com.hanung.laporkampus.model.Laporan
import com.hanung.laporkampus.model.StatusLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class PenyimpananLaporan(awal: List<Laporan> = buatContohLaporan(20)) {

    private val _daftar = MutableStateFlow(awal)
    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    fun tambah(judul: String, lokasi: String, deskripsi: String, waktu: Long) {
        _daftar.update { lama ->
            val idBaru = (lama.maxOfOrNull { it.id } ?: 0) + 1
            lama + Laporan(idBaru, judul, lokasi, deskripsi, waktu)
        }
    }

    fun ubahStatus(id: Int, status: StatusLaporan) {
        _daftar.update { lama ->
            lama.map { if (it.id == id) it.copy(status = status) else it }
        }
    }
}

val penyimpananLaporan = PenyimpananLaporan()
