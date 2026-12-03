package com.hanung.laporkampus.data

import com.hanung.laporkampus.model.Laporan
import com.hanung.laporkampus.model.StatusLaporan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update

class PenyimpananLaporan(awal: List<Laporan> = emptyList()) : RepositoriLaporan {

    private val _daftar = MutableStateFlow(awal)
    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    override fun pantauSemua(): Flow<List<Laporan>> = daftar

    override fun pantauSatu(id: Int): Flow<Laporan?> = daftar.map { semua -> semua.find { it.id == id } }

    override suspend fun segarkan() = Unit

    override suspend fun kirim(judul: String, lokasi: String, deskripsi: String): Laporan {
        val idBaru = (_daftar.value.maxOfOrNull { it.id } ?: 0) + 1
        val laporan = Laporan(idBaru, judul, lokasi, deskripsi, waktu = idBaru * 60_000L)
        _daftar.update { listOf(laporan) + it }
        return laporan
    }

    override suspend fun ubahStatus(id: Int, status: StatusLaporan) {
        _daftar.update { lama -> lama.map { if (it.id == id) it.copy(status = status) else it } }
    }
}

class DrafMemori : PenyimpananDraf {
    private var isi: DrafLaporan? = null
    override suspend fun ambil(): DrafLaporan? = isi
    override suspend fun simpan(draf: DrafLaporan) {
        isi = draf
    }
    override suspend fun hapus() {
        isi = null
    }
}
