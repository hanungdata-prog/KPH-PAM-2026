fun main(args: Array<String>) {
    when (args.firstOrNull()) {
        "p10-tanpatest" -> latihanTanpaKotlinTest()
        "p10-stacktrace" -> latihanStackTrace()
        else -> println("Pilih latihan: p10-tanpatest, p10-stacktrace")
    }
}
