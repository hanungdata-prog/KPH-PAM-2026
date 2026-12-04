package com.hanung.laporkampus.data

import com.hanung.laporkampus.model.Laporan
import com.hanung.laporkampus.model.StatusLaporan

private val daftarLokasi = listOf("GKU 1", "GKU 2", "Labtek 1", "Labtek 3", "Perpustakaan", "Masjid At-Tanwir")
private val daftarMasalah = listOf("Lampu mati", "Keran bocor", "AC rusak", "Kursi patah", "Proyektor buram", "Wifi lambat")

fun buatContohLaporan(jumlah: Int): List<Laporan> {
    val hasil = mutableListOf<Laporan>()
    ulangi(jumlah) { i ->
        val status = when (i % 4) {
            0 -> StatusLaporan.Baru
            1 -> StatusLaporan.Diproses
            2 -> StatusLaporan.Selesai
            else -> StatusLaporan.Ditolak("Bukan wewenang sarpras")
        }
        hasil.add(
            Laporan(
                id = i + 1,
                judul = daftarMasalah[i % daftarMasalah.size],
                lokasi = daftarLokasi[i % daftarLokasi.size],
                deskripsi = "Laporan contoh nomor ${i + 1}",
                waktu = 28_800_000L + i * 300_000L,
                status = status,
            ),
        )
    }
    return hasil
}

fun ulangi(kali: Int, aksi: (Int) -> Unit) {
    var i = 0
    while (i < kali) {
        aksi(i)
        i++
    }
}
