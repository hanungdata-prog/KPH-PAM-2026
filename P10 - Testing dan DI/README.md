# P10 - Testing dan DI

LaporKampus sampai tugas praktikum minggu 10. Yang ditambahkan minggu ini: Unit test, test ViewModel, UI test, dan Koin untuk dependency injection.

Hands-on minggu ini ada di modul `handson`, latihan console di modul `latihan`.

## Cara menjalankan

Jalankan dari folder ini.

- Desktop: `./gradlew :desktopApp:run`
- Android: `./gradlew :androidApp:installDebug`
- Test LaporKampus: `./gradlew :shared:jvmTest`
- Latihan console: `./gradlew :latihan:run --args="p10-tanpatest"` (pilihan lain: `p10-stacktrace`)
- Menu hands-on: `./gradlew :handson:run`
- Test hands-on dan coverage: `./gradlew :handson:jvmTest :handson:koverLogJvm`

## Tangkapan layar

Diambil dari versi desktop.

![asisten-gagal](gambar/asisten-gagal.png)
![asisten](gambar/asisten.png)
![beranda](gambar/beranda.png)
![daftar-error](gambar/daftar-error.png)
![detail-kosong](gambar/detail-kosong.png)
![detail](gambar/detail.png)
![form](gambar/form.png)
![offline](gambar/offline.png)
![profil](gambar/profil.png)
![riwayat](gambar/riwayat.png)

Coverage hands-on (`./gradlew :handson:koverLogJvm`): application line coverage 100%.
