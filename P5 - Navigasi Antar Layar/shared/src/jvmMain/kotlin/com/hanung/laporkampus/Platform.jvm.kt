package com.hanung.laporkampus

class PlatformDesktop : Platform {
    override val nama: String = "Desktop (Java ${System.getProperty("java.version")})"
}

actual fun ambilPlatform(): Platform = PlatformDesktop()
