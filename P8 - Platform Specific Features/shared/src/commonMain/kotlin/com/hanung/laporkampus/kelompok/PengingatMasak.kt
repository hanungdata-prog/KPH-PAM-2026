package com.hanung.laporkampus.kelompok

interface PengingatMasak {
    fun pasang(namaResep: String, menit: Int)
    fun batal(namaResep: String)
}

class PengingatMasakPalsu : PengingatMasak {
    val terpasang = mutableMapOf<String, Int>()

    override fun pasang(namaResep: String, menit: Int) {
        terpasang[namaResep] = menit
    }

    override fun batal(namaResep: String) {
        terpasang.remove(namaResep)
    }
}
