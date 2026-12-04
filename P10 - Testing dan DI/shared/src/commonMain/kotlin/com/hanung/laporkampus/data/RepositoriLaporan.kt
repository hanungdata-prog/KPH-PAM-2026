package com.hanung.laporkampus.data

import com.hanung.laporkampus.model.Laporan
import com.hanung.laporkampus.model.StatusLaporan
import kotlinx.coroutines.flow.Flow

interface RepositoriLaporan {
    fun pantauSemua(): Flow<List<Laporan>>
    fun pantauSatu(id: Int): Flow<Laporan?>
    suspend fun segarkan()
    suspend fun kirim(judul: String, lokasi: String, deskripsi: String): Laporan
    suspend fun ubahStatus(id: Int, status: StatusLaporan)
}

data class DrafLaporan(val judul: String, val lokasi: String, val deskripsi: String)

interface PenyimpananDraf {
    suspend fun ambil(): DrafLaporan?
    suspend fun simpan(draf: DrafLaporan)
    suspend fun hapus()
}
