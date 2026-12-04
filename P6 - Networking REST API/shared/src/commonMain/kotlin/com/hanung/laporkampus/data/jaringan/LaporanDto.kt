package com.hanung.laporkampus.data.jaringan

import com.hanung.laporkampus.model.Laporan
import com.hanung.laporkampus.model.StatusLaporan
import kotlinx.serialization.Serializable

@Serializable
data class LaporanDto(
    val userId: Int,
    val id: Int = 0,
    val title: String,
    val body: String,
)

private val daftarGedung = listOf("GKU 1", "GKU 2", "Labtek 1", "Labtek 3", "Perpustakaan", "Masjid At-Tanwir")

fun LaporanDto.keLaporan(): Laporan = Laporan(
    id = id,
    judul = title.replaceFirstChar { it.uppercase() }.take(40),
    lokasi = daftarGedung[id % daftarGedung.size],
    deskripsi = body.replace("\n", " "),
    waktu = 28_800_000L + id * 600_000L,
    status = when (id % 3) {
        0 -> StatusLaporan.Selesai
        1 -> StatusLaporan.Baru
        else -> StatusLaporan.Diproses
    },
)
