fun main(args: Array<String>) {
    when (args.firstOrNull()) {
        "p8-gedung" -> latihanGedung()
        else -> println("Pilih latihan: p8-gedung")
    }
}
