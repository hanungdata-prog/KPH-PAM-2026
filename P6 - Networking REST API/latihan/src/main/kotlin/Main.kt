fun main(args: Array<String>) {
    when (args.firstOrNull()) {
        "p6-json" -> latihanJson()
        else -> println("Pilih latihan: p6-json")
    }
}
