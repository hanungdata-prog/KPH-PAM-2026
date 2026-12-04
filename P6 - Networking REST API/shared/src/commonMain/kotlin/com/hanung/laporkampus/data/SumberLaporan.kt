package com.hanung.laporkampus.data

import com.hanung.laporkampus.data.jaringan.Api
import com.hanung.laporkampus.data.jaringan.buatClient
import com.hanung.laporkampus.data.jaringan.LaporanDto
import com.hanung.laporkampus.data.jaringan.keLaporan
import com.hanung.laporkampus.model.Laporan

interface SumberLaporan {
    suspend fun ambilSemua(): List<Laporan>
    suspend fun kirim(judul: String, lokasi: String, deskripsi: String): Laporan
}

class SumberLaporanJaringan(private val api: Api) : SumberLaporan {

    override suspend fun ambilSemua(): List<Laporan> = api.ambilSemua().map { it.keLaporan() }

    override suspend fun kirim(judul: String, lokasi: String, deskripsi: String): Laporan {
        val hasil = api.kirim(LaporanDto(userId = 1, title = judul, body = deskripsi))
        return hasil.keLaporan().copy(judul = judul, lokasi = lokasi)
    }
}

val sumberLaporan: SumberLaporan by lazy { SumberLaporanJaringan(Api(buatClient())) }
