package com.hanung.handson.p1

actual fun getPlatformName(): String = "Desktop JVM ${System.getProperty("java.version")}"
