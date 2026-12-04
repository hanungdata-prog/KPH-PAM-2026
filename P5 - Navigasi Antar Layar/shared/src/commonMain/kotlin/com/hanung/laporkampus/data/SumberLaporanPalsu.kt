package com.hanung.laporkampus.data

import com.hanung.laporkampus.model.Laporan
import com.hanung.laporkampus.model.StatusLaporan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext

class SumberLaporanPalsu {

    private val contoh = listOf(
        Laporan(1, "Lampu kelas mati", "GKU 1 ruang 204", "Dua lampu depan tidak menyala", 1_000),
        Laporan(2, "Keran bocor", "Toilet Labtek 3", "Air menetes terus", 2_000, StatusLaporan.Diproses),
        Laporan(3, "AC tidak dingin", "GKU 2 ruang 301", "AC hanya mengeluarkan angin", 3_000, StatusLaporan.Selesai, "https://contoh.id/ac.jpg"),
    )

    suspend fun ambilProfil(): String {
        delay(1000)
        return "Hanung Akbar Pramusintho"
    }

    suspend fun ambilRiwayat(): List<Laporan> {
        delay(1500)
        return contoh
    }

    suspend fun muatDetail(id: Int): Laporan? = withContext(Dispatchers.IO) {
        delay(300)
        contoh.find { it.id == id }
    }

    fun pantau(id: Int): Flow<Laporan> = flow {
        val awal = contoh.first { it.id == id }
        emit(awal.copy(status = StatusLaporan.Baru))
        delay(500)
        emit(awal.copy(status = StatusLaporan.Diproses))
        delay(500)
        emit(awal.copy(status = StatusLaporan.Selesai))
    }
}
