fun main(args: Array<String>) {
    when (args.firstOrNull()) {
        "p4-stateflow" -> latihanStateFlow()
        else -> println("Pilih latihan: p4-stateflow")
    }
}
