import com.hanung.laporkampus.ui.form.FormLaporanUiState

fun periksa(nama: String, hasil: Boolean, harapan: Boolean) {
    val tanda = if (hasil == harapan) "LULUS" else "GAGAL"
    println("$tanda  $nama (dapat $hasil, harap $harapan)")
}

fun latihanTanpaKotlinTest() {
    periksa("judul pendek", FormLaporanUiState(judul = "AC", lokasi = "GKU 2").bisaKirim, false)
    periksa("lokasi spasi", FormLaporanUiState(judul = "Lampu mati", lokasi = "   ").bisaKirim, false)
    periksa("isian benar", FormLaporanUiState(judul = "Lampu mati", lokasi = "GKU 1").bisaKirim, true)
}

fun hitungLuasPapan(lebar: String, tinggi: String): Int = lebar.toInt() * tinggi.toInt()

fun tampilkanLuas(lebar: String, tinggi: String) {
    println("Luas papan pengumuman: ${hitungLuasPapan(lebar, tinggi)} cm2")
}

fun latihanStackTrace() {
    tampilkanLuas("120", "80")
    try {
        tampilkanLuas("120", "")
    } catch (galat: NumberFormatException) {
        println(galat.stackTraceToString().lines().take(6).joinToString("\n"))
    }
}
