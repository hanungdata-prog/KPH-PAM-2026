import kotlin.math.sqrt

data class Gedung(val nama: String, val x: Double, val y: Double)

fun gedungTerdekat(x: Double, y: Double, daftar: List<Gedung>): Gedung? =
    daftar.minByOrNull { gedung ->
        val dx = gedung.x - x
        val dy = gedung.y - y
        sqrt(dx * dx + dy * dy)
    }

fun latihanGedung() {
    val kampus = listOf(
        Gedung("GKU 1", 0.0, 0.0),
        Gedung("Labtek 3", 4.0, 3.0),
        Gedung("Perpustakaan", -2.0, 5.0),
    )
    println("Terdekat dari (3, 3): ${gedungTerdekat(3.0, 3.0, kampus)?.nama}")
    val tambahan = kampus + Gedung("Masjid At-Tanwir", 3.0, 2.5)
    println("Setelah gedung keempat: ${gedungTerdekat(3.0, 3.0, tambahan)?.nama}")
    println("Daftar kosong: ${gedungTerdekat(3.0, 3.0, emptyList())}")
}
