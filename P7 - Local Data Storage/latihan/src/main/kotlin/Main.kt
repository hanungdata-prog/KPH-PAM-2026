fun main(args: Array<String>) {
    when (args.firstOrNull()) {
        "p7-offline" -> latihanOffline()
        else -> println("Pilih latihan: p7-offline")
    }
}
