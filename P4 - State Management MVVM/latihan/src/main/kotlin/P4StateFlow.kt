import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun latihanStateFlow() = runBlocking {
    val hitungan = MutableStateFlow(0)
    val pengamat = launch {
        hitungan.take(3).collect { println("Pengamat melihat: $it") }
    }
    delay(100)
    hitungan.value = 3
    delay(100)
    hitungan.value = 3
    hitungan.value = 1
    hitungan.value = 2
    delay(100)
    hitungan.value = 5
    pengamat.join()
    println("Nilai akhir: ${hitungan.value}")
}
