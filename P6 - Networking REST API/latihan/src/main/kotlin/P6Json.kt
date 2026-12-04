import com.hanung.laporkampus.data.jaringan.artiStatus
import com.hanung.laporkampus.data.jaringan.pesanUntuk
import com.hanung.laporkampus.kelompok.ApiResep
import com.hanung.laporkampus.kelompok.keResep
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json

fun buatClientResep(abaikanKunciLain: Boolean) = HttpClient {
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = abaikanKunciLain })
    }
}

fun latihanJson() = runBlocking {
    listOf(200, 301, 404, 500).forEach { println("$it -> ${artiStatus(it)}") }

    val longgar = ApiResep(buatClientResep(abaikanKunciLain = true))
    val hasil = longgar.cari("chicken").take(3).map { it.keResep() }
    hasil.forEach { println("Resep: ${it.nama} (${it.catatan})") }

    val ketat = ApiResep(buatClientResep(abaikanKunciLain = false))
    try {
        ketat.cari("chicken")
    } catch (galat: Exception) {
        println("Galat saat ignoreUnknownKeys = false:")
        println(galat.message?.lines()?.take(2)?.joinToString("\n"))
        println("Pesan untuk pengguna: ${pesanUntuk(galat)}")
    }
}
