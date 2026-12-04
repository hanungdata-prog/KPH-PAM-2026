package com.hanung.laporkampus.data.lokal

import app.cash.sqldelight.db.SqlDriver

expect class DriverFactory {
    fun buatDriver(): SqlDriver
}
