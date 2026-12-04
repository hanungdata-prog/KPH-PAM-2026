package com.hanung.laporkampus

const val NAMA_SAYA = "Hanung Akbar Pramusintho"
const val NIM_SAYA = "124140207"

class Sapaan {
    private val platform = ambilPlatform()

    fun sapa(): String = "Halo, $NAMA_SAYA!"

    fun infoPlatform(): String = "Berjalan di ${platform.nama}"
}
