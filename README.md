# KPH-PAM-2026 - LaporKampus

Repository latihan pribadi mata kuliah Pengembangan Aplikasi Mobile (IF25-22017) kelas RA.

- Nama: Hanung Akbar Pramusintho
- NIM: 124140207

LaporKampus adalah aplikasi untuk melaporkan kerusakan fasilitas kampus, misalnya lampu kelas mati atau AC bocor. Aplikasi dibuat dengan Kotlin Multiplatform dan Compose Multiplatform, jalan di Android dan desktop.

## Isi repository

| Folder | Isi |
| --- | --- |
| `shared` | Kode utama LaporKampus yang dipakai bersama Android dan desktop |
| `androidApp` | Pembuka aplikasi untuk Android |
| `desktopApp` | Pembuka aplikasi untuk desktop, plus tugas `ambilGambar` untuk screenshot |
| `latihan` | Latihan console tiap minggu (coroutine, flow, koleksi, json, dan lain-lain) |
| `handson` | Hands-on P1 sampai P11 dari dosen, sudah dipindah ke versi library yang sama |
| `gambar` | Screenshot aplikasi |

## Cara menjalankan

- Desktop: `./gradlew :desktopApp:run`
- Android: `./gradlew :androidApp:installDebug`
- Test LaporKampus: `./gradlew :shared:jvmTest`
- Latihan console: `./gradlew :latihan:run --args="p2-coroutine"` (nama latihan lain muncul kalau `--args` dikosongkan)
- Menu hands-on: `./gradlew :handson:run`
- Test hands-on P11 dan coverage: `./gradlew :handson:jvmTest :handson:koverLogJvm`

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

Semua rute ada di `shared/src/commonMain/kotlin/com/hanung/laporkampus/navigasi/Rute.kt`. Rute detail membawa `id` laporan, jadi layar detail tahu laporan mana yang harus dibuka.

## Alamat API

- Daftar dan kirim laporan: `https://jsonplaceholder.typicode.com/posts` (API latihan, data yang dikirim tidak benar-benar tersimpan di server)
- Asisten AI: `https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent`

## Kunci Gemini

Kunci API tidak ditaruh di kode dan tidak ikut di-commit. Cara memasangnya:

1. Buat kunci di Google AI Studio.
2. Buka file `local.properties` di folder utama project (file ini sudah ada di `.gitignore`).
3. Tambahkan satu baris: nama `GEMINI_API_KEY`, tanda sama dengan, lalu kuncinya.
4. Build ulang. Tugas Gradle `buatKunciRahasia` akan membaca baris itu dan membuat file Kotlin di folder `build`, jadi kuncinya tidak pernah masuk ke folder `src`.

Kalau kunci belum diisi, layar Asisten tetap bisa dicoba karena ada `AsistenPalsu` untuk latihan.

## Screenshot

Screenshot dibuat dari versi desktop dengan `./gradlew :desktopApp:ambilGambar`.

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

Ada 13 test di modul `shared`: cek tombol kirim (`BisaKirimTest`), ViewModel form dan asisten, sumber resep palsu, UI test form, dan modul Koin. Di modul `handson` ada 8 test untuk P11 (Counter, SessionLogger dengan jam palsu, dan modul Koin), dengan line coverage 100% untuk kelas yang dites.
