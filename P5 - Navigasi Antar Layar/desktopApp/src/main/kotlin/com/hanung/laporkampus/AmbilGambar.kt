package com.hanung.laporkampus

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.ImageComposeScene
import androidx.compose.ui.unit.Density
import com.hanung.laporkampus.data.penyimpananLaporan
import com.hanung.laporkampus.ui.LayarProfil
import com.hanung.laporkampus.ui.LayarRiwayat
import com.hanung.laporkampus.ui.detail.DetailViewModel
import com.hanung.laporkampus.ui.detail.LayarDetail
import com.hanung.laporkampus.ui.form.FormLaporanUiState
import com.hanung.laporkampus.ui.form.IsiFormLaporan
import java.io.File
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import org.jetbrains.skia.EncodedImageFormat

suspend fun simpanGambar(nama: String, isi: @Composable () -> Unit) {
    val scene = ImageComposeScene(width = 540, height = 1080, density = Density(1.5f)) {
        MaterialTheme { Surface { isi() } }
    }
    var gambar = scene.render(0)
    repeat(5) { ke ->
        delay(100)
        gambar = scene.render((ke + 1) * 500_000_000L)
    }
    val folder = File("gambar").apply { mkdirs() }
    File(folder, "$nama.png").writeBytes(gambar.encodeToData(EncodedImageFormat.PNG)!!.bytes)
    scene.close()
    println("Tersimpan gambar/$nama.png")
}

fun main(args: Array<String>) {
    runBlocking(Dispatchers.Main) { ambilSemua(args.toSet()) }
    kotlin.system.exitProcess(0)
}

suspend fun ambilSemua(pilihan: Set<String>) {
    fun mau(nama: String) = pilihan.isEmpty() || nama in pilihan

    if (mau("beranda")) simpanGambar("beranda") { App() }
    if (mau("form")) simpanGambar("form") {
        IsiFormLaporan(
            state = FormLaporanUiState(judul = "AC", lokasi = "GKU 2"),
            onUbahJudul = {}, onUbahLokasi = {}, onUbahDeskripsi = {},
            onKirim = {}, onKosongkan = {}, onBatal = {},
        )
    }
    if (mau("detail")) simpanGambar("detail") {
        LayarDetail(viewModel = DetailViewModel(3, penyimpananLaporan), onKembali = {})
    }
    if (mau("detail-kosong")) simpanGambar("detail-kosong") {
        LayarDetail(viewModel = DetailViewModel(999, penyimpananLaporan), onKembali = {})
    }
    if (mau("riwayat")) simpanGambar("riwayat") {
        LayarRiwayat(daftar = penyimpananLaporan.daftar.value, onKlikLaporan = {})
    }
    if (mau("profil")) simpanGambar("profil") { LayarProfil() }
}
