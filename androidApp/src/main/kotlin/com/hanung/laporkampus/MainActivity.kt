package com.hanung.laporkampus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.hanung.laporkampus.data.Wadah
import com.hanung.laporkampus.data.lokal.DriverFactory
import com.hanung.laporkampus.platform.KonteksAplikasi

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        KonteksAplikasi.konteks = applicationContext
        Wadah.siapkan(DriverFactory(applicationContext))
        setContent {
            App()
        }
    }
}
