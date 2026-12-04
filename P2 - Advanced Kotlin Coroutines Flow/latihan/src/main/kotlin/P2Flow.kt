import com.hanung.laporkampus.data.SumberLaporanPalsu
import com.hanung.laporkampus.model.StatusLaporan
import com.hanung.laporkampus.model.label
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking
import kotlin.time.measureTime

fun latihanFlow() = runBlocking {
    val sumber = SumberLaporanPalsu()
    val aliran = sumber.pantau(1)

    val lama = measureTime {
        aliran.collect { println("Pengamat pertama: ${it.status.label()}") }
        aliran.collect { println("Pengamat kedua: ${it.status.label()}") }
    }
    println("Lama dua kali collect: $lama")

    aliran
        .filter { it.status != StatusLaporan.Baru }
        .map { it.status.label() }
        .collect { println("filter lalu map: $it") }

    aliran
        .map { it.status.label() }
        .filter { it != "Baru" }
        .collect { println("map lalu filter: $it") }
}
