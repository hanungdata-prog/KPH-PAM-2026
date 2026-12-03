package com.hanung.laporkampus

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.hanung.laporkampus.data.lokal.DriverFactory

fun main() {
    application {
        Window(onCloseRequest = ::exitApplication, title = "LaporKampus") {
            App(DriverFactory())
        }
    }
}
