# P4 - State Management MVVM

LaporKampus sampai tugas praktikum minggu 4. Yang ditambahkan minggu ini: Form laporan dengan state hoisting, `ViewModel`, dan `StateFlow`.

Hands-on minggu ini ada di modul `handson`, latihan console di modul `latihan`.

## Cara menjalankan

Jalankan dari folder ini.

- Desktop: `./gradlew :desktopApp:run`
- Android: `./gradlew :androidApp:installDebug`
- Latihan console: `./gradlew :latihan:run --args="p4-stateflow"` 
- Menu hands-on: `./gradlew :handson:run`

## Tangkapan layar

Diambil dari versi desktop.

![kosongkan-benar](gambar/kosongkan-benar.png)
![kosongkan-salah](gambar/kosongkan-salah.png)
![pesan-galat-judul](gambar/pesan-galat-judul.png)

Android, form diisi lalu layar diputar. Isinya tetap ada karena rememberSaveable.

![rotasi-android](gambar/rotasi-android.png)
