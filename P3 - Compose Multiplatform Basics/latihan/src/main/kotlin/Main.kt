fun main(args: Array<String>) {
    when (args.firstOrNull()) {
        "p3-koleksi" -> latihanKoleksi()
        else -> println("Pilih latihan: p3-koleksi")
    }
}
