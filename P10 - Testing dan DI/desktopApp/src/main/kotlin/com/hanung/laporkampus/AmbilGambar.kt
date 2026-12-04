package com.hanung.laporkampus

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.ImageComposeScene
import androidx.compose.ui.unit.Density
import com.hanung.laporkampus.data.buatContohLaporan
import com.hanung.laporkampus.data.jaringan.pesanUntuk
import com.hanung.laporkampus.ai.AsistenGagal
import com.hanung.laporkampus.ai.AsistenGemini
import com.hanung.laporkampus.ai.AsistenPalsu
import com.hanung.laporkampus.ai.GEMINI_API_KEY
import com.hanung.laporkampus.data.jaringan.buatClient
import com.hanung.laporkampus.ui.asisten.AsistenUiState
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withTimeout
import com.hanung.laporkampus.data.PenyimpananLaporan
import com.hanung.laporkampus.ui.asisten.AsistenViewModel
import com.hanung.laporkampus.ui.asisten.LayarAsisten
import com.hanung.laporkampus.data.lokal.DriverFactory
import com.hanung.laporkampus.ui.LayarUtama
import com.hanung.laporkampus.ui.daftar.DaftarUiState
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
    repeat(10) { ke ->
        delay(300)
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

    val contoh = PenyimpananLaporan(buatContohLaporan(20))

    if (mau("beranda")) simpanGambar("beranda") { App(DriverFactory(berkas = null)) }
    if (mau("daftar-error")) simpanGambar("daftar-error") {
        LayarUtama(
            state = DaftarUiState.Error(pesanUntuk(java.net.UnknownHostException("jsonplaceholder.typicode.com"))),
            onKlikLaporan = {},
            onCobaLagi = {},
        )
    }
    if (mau("offline")) simpanGambar("offline") {
        LayarUtama(
            state = DaftarUiState.Berhasil(contoh.daftar.value, pesanOffline = "Tidak ada koneksi internet"),
            onKlikLaporan = {},
            onCobaLagi = {},
        )
    }
    if (mau("form")) simpanGambar("form") {
        IsiFormLaporan(
            state = FormLaporanUiState(judul = "AC", lokasi = "GKU 2"),
            onUbahJudul = {}, onUbahLokasi = {}, onUbahDeskripsi = {},
            onKirim = {}, onKosongkan = {}, onBatal = {},
        )
    }
    if (mau("detail")) simpanGambar("detail") {
        LayarDetail(viewModel = DetailViewModel(3, contoh), onKembali = {})
    }
    if (mau("detail-kosong")) simpanGambar("detail-kosong") {
        LayarDetail(viewModel = DetailViewModel(999, contoh), onKembali = {})
    }
    if (mau("riwayat")) simpanGambar("riwayat") {
        LayarRiwayat(daftar = contoh.daftar.value, onKlikLaporan = {})
    }
    if (mau("asisten")) {
        val asisten = if (GEMINI_API_KEY.isBlank()) AsistenPalsu() else AsistenGemini(buatClient(), GEMINI_API_KEY)
        val vm = AsistenViewModel(asisten)
        val judul = "Stop kontak berasap"
        val deskripsi = "Ada percikan api di stop kontak Labtek 3"
        for (coba in 1..8) {
            vm.minta(judul, deskripsi)
            withTimeout(10_000) { vm.state.first { it is AsistenUiState.Memuat } }
            withTimeout(60_000) { vm.state.first { it is AsistenUiState.Saran || it is AsistenUiState.Gagal } }
            if (vm.state.value is AsistenUiState.Saran) break
            println("Percobaan $coba gagal, ulang lagi")
            delay(10_000)
        }
        println("Asisten: ${vm.state.value}")
        simpanGambar("asisten") { LayarAsisten(vm, judulAwal = judul, deskripsiAwal = deskripsi) }
    }
    if (mau("asisten-gagal")) {
        val vm = AsistenViewModel(AsistenGagal())
        vm.minta("Lampu mati", "Lampu kelas mati")
        simpanGambar("asisten-gagal") { LayarAsisten(vm, judulAwal = "Lampu mati", deskripsiAwal = "Lampu kelas mati") }
    }
    if (mau("profil")) simpanGambar("profil") { LayarProfil() }
}
