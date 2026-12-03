fun main(args: Array<String>) {
    when (args.firstOrNull()) {
        "p2-coroutine" -> latihanCoroutine()
        "p2-flow" -> latihanFlow()
        "p2-network" -> latihanNetworkResult()
        "handson-p2-1" -> handson.handson1Paralel()
        "handson-p2-2" -> handson.handson2Sensor()
        "handson-p2-3" -> handson.handson3Counter()
        "p3-koleksi" -> latihanKoleksi()
        "p4-stateflow" -> latihanStateFlow()
        "p6-json" -> latihanJson()
        "p7-offline" -> latihanOffline()
        "p8-gedung" -> latihanGedung()
        "p9-asisten" -> latihanAsisten()
        "p10-tanpatest" -> latihanTanpaKotlinTest()
        "p10-stacktrace" -> latihanStackTrace()
        else -> println("Pilih latihan: p2-coroutine, p2-flow, p2-network, p3-koleksi, p4-stateflow, p6-json, p7-offline, p8-gedung, p9-asisten, p10-tanpatest, p10-stacktrace, handson-p2-1, handson-p2-2, handson-p2-3")
    }
}
