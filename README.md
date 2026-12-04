# KPH-PAM-2026 - LaporKampus

Repository latihan pribadi mata kuliah Pengembangan Aplikasi Mobile (IF25-22017) kelas RA.

- Nama: Hanung Akbar Pramusintho
- NIM: 124140207

LaporKampus adalah aplikasi untuk melaporkan kerusakan fasilitas kampus, misalnya lampu kelas mati atau AC bocor. Aplikasi dibuat dengan Kotlin Multiplatform dan Compose Multiplatform, jalan di Android dan desktop.

## Isi repository

Tiap pertemuan punya folder sendiri. Isinya proyek Gradle LaporKampus sesuai keadaan tugas praktikum minggu itu, ditambah latihan dan hands-on minggu itu.

| Folder | Isi |
| --- | --- |
| [`P1 - Pengenalan MK dan Setup Environment`](<P1 - Pengenalan MK dan Setup Environment>) | Tugas minggu 1, hands-on |
| [`P2 - Advanced Kotlin Coroutines Flow`](<P2 - Advanced Kotlin Coroutines Flow>) | Tugas minggu 2, latihan console, hands-on |
| [`P3 - Compose Multiplatform Basics`](<P3 - Compose Multiplatform Basics>) | Tugas minggu 3, latihan console, hands-on |
| [`P4 - State Management MVVM`](<P4 - State Management MVVM>) | Tugas minggu 4, latihan console, hands-on |
| [`P5 - Navigasi Antar Layar`](<P5 - Navigasi Antar Layar>) | Tugas minggu 5, hands-on |
| [`P6 - Networking REST API`](<P6 - Networking REST API>) | Tugas minggu 6, latihan console, hands-on |
| [`P7 - Local Data Storage`](<P7 - Local Data Storage>) | Tugas minggu 7, latihan console, hands-on |
| [`P8 - Platform Specific Features`](<P8 - Platform Specific Features>) | Tugas minggu 8, latihan console, hands-on |
| [`P9 - Integrasi AI API`](<P9 - Integrasi AI API>) | Tugas minggu 9, latihan console, hands-on |
| [`P10 - Testing dan DI`](<P10 - Testing dan DI>) | Tugas minggu 10, latihan console, hands-on |
| `gambar` | Screenshot aplikasi |

Di dalam tiap folder ada `shared` (kode utama LaporKampus), `androidApp`, `desktopApp`, lalu `latihan` dan `handson` kalau minggu itu ada. Cara menjalankannya ada di README masing-masing folder. Versi paling lengkap ada di folder P10.

## Fitur per minggu

| Minggu | Yang ditambahkan |
| --- | --- |
| 1 | Sapaan nama, NIM, dan nama platform pakai `expect`/`actual` |
| 2 | Model `Laporan`, status pakai `sealed class`, coroutine dan Flow |
| 3 | Kartu laporan dan daftar pakai `LazyColumn` |
| 4 | Form laporan dengan state hoisting, `ViewModel`, dan `StateFlow` |
| 5 | Navigasi `NavHost` dengan rute bertipe, menu bawah, layar detail |
| 6 | Ambil dan kirim laporan lewat internet pakai Ktor, ada tampilan memuat, error, dan kosong |
| 7 | Simpan laporan di SQLDelight (offline-first) dan draf form tersimpan otomatis |
| 8 | Getar dan tombol foto kamera pakai `expect`/`actual`, izin kamera |
| 9 | Asisten AI Gemini yang membalas JSON terstruktur |
| 10 | Unit test, test ViewModel, UI test, dan Koin untuk dependency injection |

## Peta navigasi

```
Menu bawah: Beranda | Riwayat | Asisten | Profil

Beranda (RuteBeranda)
 ├── tombol + ──> Form laporan (RuteForm)
 └── klik kartu ──> Detail laporan (RuteDetail(id))
Riwayat (RuteRiwayat)
Asisten (RuteAsisten)
Profil (RuteProfil)
```

Semua rute ada di `P10 - Testing dan DI/shared/src/commonMain/kotlin/com/hanung/laporkampus/navigasi/Rute.kt`. Rute detail membawa `id` laporan, jadi layar detail tahu laporan mana yang harus dibuka.

## Alamat API

- Daftar dan kirim laporan: `https://jsonplaceholder.typicode.com/posts` (API latihan, data yang dikirim tidak benar-benar tersimpan di server)
- Asisten AI: `https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent`

## Kunci Gemini

Kunci API tidak ditaruh di kode dan tidak ikut di-commit. Cara memasangnya:

1. Buat kunci di Google AI Studio.
2. Buka file `local.properties` di folder P9 atau P10 (file ini sudah ada di `.gitignore`).
3. Tambahkan satu baris: nama `GEMINI_API_KEY`, tanda sama dengan, lalu kuncinya.
4. Build ulang. Tugas Gradle `buatKunciRahasia` akan membaca baris itu dan membuat file Kotlin di folder `build`, jadi kuncinya tidak pernah masuk ke folder `src`.

Kalau kunci belum diisi, layar Asisten tetap bisa dicoba karena ada `AsistenPalsu` untuk latihan.

## Screenshot

Screenshot dibuat dari versi desktop P10 dengan `./gradlew :desktopApp:ambilGambar`.

| Beranda | Daftar gagal dimuat | Mode offline |
| --- | --- | --- |
| ![Beranda](gambar/beranda.png) | ![Error](gambar/daftar-error.png) | ![Offline](gambar/offline.png) |

| Form laporan | Detail | Detail tidak ditemukan |
| --- | --- | --- |
| ![Form](gambar/form.png) | ![Detail](gambar/detail.png) | ![Detail kosong](gambar/detail-kosong.png) |

| Riwayat | Asisten | Asisten gagal |
| --- | --- | --- |
| ![Riwayat](gambar/riwayat.png) | ![Asisten](gambar/asisten.png) | ![Asisten gagal](gambar/asisten-gagal.png) |

| Profil |
| --- |
| ![Profil](gambar/profil.png) |

## Test

Di folder P10 ada 13 test di modul `shared`: cek tombol kirim (`BisaKirimTest`), ViewModel form dan asisten, sumber resep palsu, UI test form, dan modul Koin. Di modul `handson` P10 ada 8 test (Counter, SessionLogger dengan jam palsu, dan modul Koin), dengan line coverage 100% untuk kelas yang dites.
