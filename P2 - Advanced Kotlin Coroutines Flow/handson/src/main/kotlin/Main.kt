fun main(args: Array<String>) {
    when (args.firstOrNull()) {
        "1" -> handson.handson1Paralel()
        "2" -> handson.handson2Sensor()
        "3" -> handson.handson3Counter()
        else -> println("Pilih hands-on: 1, 2, atau 3")
    }
}
