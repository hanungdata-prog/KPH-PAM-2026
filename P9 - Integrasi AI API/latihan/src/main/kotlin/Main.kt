fun main(args: Array<String>) {
    when (args.firstOrNull()) {
        "p9-asisten" -> latihanAsisten()
        else -> println("Pilih latihan: p9-asisten")
    }
}
