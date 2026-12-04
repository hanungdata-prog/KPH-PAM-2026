package com.hanung.laporkampus.model

data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val deskripsi: String,
    val waktu: Long,
    val status: StatusLaporan = StatusLaporan.Baru,
    val fotoUrl: String? = null,
)

sealed class StatusLaporan {
    data object Baru : StatusLaporan()
    data object Diproses : StatusLaporan()
    data object Selesai : StatusLaporan()
    data class Ditolak(val alasan: String) : StatusLaporan()
}

fun StatusLaporan.label(): String = when (this) {
    StatusLaporan.Baru -> "Baru"
    StatusLaporan.Diproses -> "Diproses"
    StatusLaporan.Selesai -> "Selesai"
    is StatusLaporan.Ditolak -> "Ditolak: $alasan"
}

fun Laporan.ringkas(): String = "#$id $judul di $lokasi (${status.label()})"

fun Laporan.adaFoto(): Boolean = !fotoUrl.isNullOrBlank()
