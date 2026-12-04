package com.hanung.laporkampus.kelompok

data class Resep(
    val id: Int,
    val nama: String,
    val bahan: List<String>,
    val langkah: List<String>,
    val perkiraanBiaya: Int,
    val lamaMasakMenit: Int,
    val fotoUrl: String?,
    val catatan: String?,
)
