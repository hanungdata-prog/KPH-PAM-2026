package com.hanung.laporkampus

interface Platform {
    val nama: String
}

expect fun ambilPlatform(): Platform
