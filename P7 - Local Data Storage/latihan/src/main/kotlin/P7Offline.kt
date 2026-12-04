import com.hanung.laporkampus.data.SumberLaporan
import com.hanung.laporkampus.data.SumberLaporanJaringan
import com.hanung.laporkampus.data.jaringan.Api
import com.hanung.laporkampus.data.jaringan.buatClient
import com.hanung.laporkampus.data.jaringan.pesanUntuk
import com.hanung.laporkampus.data.lokal.DriverFactory
import com.hanung.laporkampus.data.lokal.SumberLaporanOffline
import com.hanung.laporkampus.data.lokal.keEntity
import com.hanung.laporkampus.db.DatabaseLaporan
import com.hanung.laporkampus.model.Laporan
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import java.io.File
import java.net.UnknownHostException

class JaringanMati : SumberLaporan {
    override suspend fun ambilSemua(): List<Laporan> = throw UnknownHostException("jsonplaceholder.typicode.com")
    override suspend fun kirim(judul: String, lokasi: String, deskripsi: String): Laporan =
        throw UnknownHostException("jsonplaceholder.typicode.com")
}

fun latihanOffline() = runBlocking {
    val berkas = File("build/latihan-offline.db").apply { delete() }

    val dbSatu = DatabaseLaporan(DriverFactory(berkas).buatDriver())
    val contoh = Laporan(1, "Lampu mati", "GKU 1", "Tes simpan", 1_000)
    dbSatu.laporanQueries.simpan(contoh.keEntity())
    dbSatu.laporanQueries.simpan(contoh.copy(judul = "Lampu mati total").keEntity())
    println("Setelah simpan dua kali: ${dbSatu.laporanQueries.semua().executeAsList()}")

    val online = SumberLaporanOffline(SumberLaporanJaringan(Api(buatClient())), dbSatu)
    online.segarkan()
    println("Online, isi database: ${online.pantauSemua().first().size} laporan")

    val dbDua = DatabaseLaporan(DriverFactory(berkas).buatDriver())
    val offline = SumberLaporanOffline(JaringanMati(), dbDua)
    try {
        offline.segarkan()
    } catch (galat: Exception) {
        println("Mode pesawat: ${pesanUntuk(galat)}")
    }
    println("Dibuka ulang saat offline, tetap tampil: ${offline.pantauSemua().first().size} laporan")

    dbDua.laporanQueries.hapusSemua()
    try {
        JaringanMati().ambilSemua()
    } catch (galat: Exception) {
        println("Urutan dibalik (hapus dulu baru ambil) lalu gagal: ${offline.pantauSemua().first().size} laporan tersisa")
    }
}
