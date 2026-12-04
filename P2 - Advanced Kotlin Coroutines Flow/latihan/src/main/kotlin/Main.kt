fun main(args: Array<String>) {
    when (args.firstOrNull()) {
        "p2-coroutine" -> latihanCoroutine()
        "p2-flow" -> latihanFlow()
        "p2-network" -> latihanNetworkResult()
        else -> println("Pilih latihan: p2-coroutine, p2-flow, p2-network")
    }
}
