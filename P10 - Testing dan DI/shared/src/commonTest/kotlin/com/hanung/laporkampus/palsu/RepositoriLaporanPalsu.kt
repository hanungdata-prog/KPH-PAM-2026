package com.hanung.laporkampus.palsu

import com.hanung.laporkampus.data.RepositoriLaporan
import com.hanung.laporkampus.model.Laporan
import com.hanung.laporkampus.model.StatusLaporan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.io.IOException

class RepositoriLaporanPalsu(var gagal: Boolean = false) : RepositoriLaporan {
    val tersimpan = MutableStateFlow<List<Laporan>>(emptyList())

    override fun pantauSemua(): Flow<List<Laporan>> = tersimpan

    override fun pantauSatu(id: Int): Flow<Laporan?> = tersimpan.map { daftar -> daftar.find { it.id == id } }

    override suspend fun segarkan() {
        if (gagal) throw IOException("mode pesawat")
    }

    override suspend fun kirim(judul: String, lokasi: String, deskripsi: String): Laporan {
        if (gagal) throw IOException("mode pesawat")
        val laporan = Laporan(tersimpan.value.size + 1, judul, lokasi, deskripsi, 0)
        tersimpan.update { it + laporan }
        return laporan
    }

    override suspend fun ubahStatus(id: Int, status: StatusLaporan) {
        tersimpan.update { daftar -> daftar.map { if (it.id == id) it.copy(status = status) else it } }
    }
}
