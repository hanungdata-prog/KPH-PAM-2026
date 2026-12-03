package com.hanung.laporkampus.palsu

import com.hanung.laporkampus.kelompok.Resep
import com.hanung.laporkampus.kelompok.SumberResep
import kotlinx.io.IOException

class SumberResepPalsu(var gagal: Boolean = false) : SumberResep {
    val semua = listOf(
        Resep(1, "Telur dadar kecap", listOf("telur", "kecap"), listOf("Kocok telur", "Goreng"), 5_000, 10, null, null),
        Resep(2, "Nasi goreng rice cooker", listOf("nasi", "kecap", "bawang"), listOf("Campur", "Masak"), 8_000, 20, null, null),
    )

    override suspend fun cari(nama: String): List<Resep> {
        if (gagal) throw IOException("mode pesawat")
        return semua.filter { it.nama.contains(nama, ignoreCase = true) }
    }
}
