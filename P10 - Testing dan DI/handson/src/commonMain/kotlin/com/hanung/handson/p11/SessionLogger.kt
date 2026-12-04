package com.hanung.handson.p11

import kotlin.time.Duration
import kotlin.time.TimeMark

class SessionLogger(private val clock: ClockProvider) {
    private var startMark: TimeMark? = null

    fun startSession() {
        startMark = clock.markNow()
    }

    fun endSession(): Duration {
        val start = startMark ?: error("Sesi belum dimulai — panggil startSession() dulu")
        return start.elapsedNow()
    }
}
