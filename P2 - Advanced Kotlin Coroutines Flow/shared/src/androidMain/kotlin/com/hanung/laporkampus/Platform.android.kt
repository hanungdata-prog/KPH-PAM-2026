package com.hanung.laporkampus

import android.os.Build

class PlatformAndroid : Platform {
    override val nama: String = "Android ${Build.VERSION.SDK_INT}"
}

actual fun ambilPlatform(): Platform = PlatformAndroid()
