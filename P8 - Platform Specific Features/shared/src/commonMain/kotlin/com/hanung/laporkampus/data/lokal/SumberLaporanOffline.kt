package com.hanung.laporkampus.data.lokal

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import app.cash.sqldelight.coroutines.mapToOneOrNull
import com.hanung.laporkampus.data.DrafLaporan
import com.hanung.laporkampus.data.PenyimpananDraf
import com.hanung.laporkampus.data.RepositoriLaporan
import com.hanung.laporkampus.data.SumberLaporan
import com.hanung.laporkampus.db.DatabaseLaporan
import com.hanung.laporkampus.db.LaporanEntity
import com.hanung.laporkampus.model.Laporan
import com.hanung.laporkampus.model.StatusLaporan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class SumberLaporanOffline(
    private val jaringan: SumberLaporan,
    private val db: DatabaseLaporan,
) : RepositoriLaporan {

    private val query = db.laporanQueries

    override fun pantauSemua(): Flow<List<Laporan>> =
        query.semua().asFlow().mapToList(Dispatchers.IO).map { daftar -> daftar.map { it.keLaporan() } }

    override fun pantauSatu(id: Int): Flow<Laporan?> =
        query.byId(id.toLong()).asFlow().mapToOneOrNull(Dispatchers.IO).map { it?.keLaporan() }

    override suspend fun segarkan() {
        val dariServer = jaringan.ambilSemua()
        withContext(Dispatchers.IO) {
            query.transaction {
                query.hapusSemua()
                dariServer.forEach { query.simpan(it.keEntity()) }
            }
        }
    }

    override suspend fun kirim(judul: String, lokasi: String, deskripsi: String): Laporan {
        val terkirim = jaringan.kirim(judul, lokasi, deskripsi)
        return withContext(Dispatchers.IO) {
            val idBaru = (query.semua().executeAsList().maxOfOrNull { it.id } ?: 0L) + 1
            val laporan = terkirim.copy(id = idBaru.toInt())
            query.simpan(laporan.keEntity())
            laporan
        }
    }

    override suspend fun ubahStatus(id: Int, status: StatusLaporan) = withContext(Dispatchers.IO) {
        query.ubahStatus(status.keTeks(), (status as? StatusLaporan.Ditolak)?.alasan, id.toLong())
        Unit
    }
}

class DrafDatabase(private val db: DatabaseLaporan) : PenyimpananDraf {
    private val query = db.drafQueries

    override suspend fun ambil(): DrafLaporan? = withContext(Dispatchers.IO) {
        query.ambilDraf().executeAsOneOrNull()?.let { DrafLaporan(it.judul, it.lokasi, it.deskripsi) }
    }

    override suspend fun simpan(draf: DrafLaporan) = withContext(Dispatchers.IO) {
        query.simpanDraf(draf.judul, draf.lokasi, draf.deskripsi)
        Unit
    }

    override suspend fun hapus() = withContext(Dispatchers.IO) {
        query.hapusDraf()
        Unit
    }
}

fun StatusLaporan.keTeks(): String = when (this) {
    StatusLaporan.Baru -> "Baru"
    StatusLaporan.Diproses -> "Diproses"
    StatusLaporan.Selesai -> "Selesai"
    is StatusLaporan.Ditolak -> "Ditolak"
}

fun teksKeStatus(teks: String, alasan: String?): StatusLaporan = when (teks) {
    "Diproses" -> StatusLaporan.Diproses
    "Selesai" -> StatusLaporan.Selesai
    "Ditolak" -> StatusLaporan.Ditolak(alasan.orEmpty())
    else -> StatusLaporan.Baru
}

fun LaporanEntity.keLaporan(): Laporan = Laporan(
    id = id.toInt(),
    judul = judul,
    lokasi = lokasi,
    deskripsi = deskripsi,
    waktu = waktu,
    status = teksKeStatus(status, alasan),
    fotoUrl = fotoUrl,
)

fun Laporan.keEntity(): LaporanEntity = LaporanEntity(
    id = id.toLong(),
    judul = judul,
    lokasi = lokasi,
    deskripsi = deskripsi,
    waktu = waktu,
    status = status.keTeks(),
    alasan = (status as? StatusLaporan.Ditolak)?.alasan,
    fotoUrl = fotoUrl,
)
