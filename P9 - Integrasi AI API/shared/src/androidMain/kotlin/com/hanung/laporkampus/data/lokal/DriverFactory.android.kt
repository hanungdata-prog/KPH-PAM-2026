package com.hanung.laporkampus.data.lokal

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import com.hanung.laporkampus.db.DatabaseLaporan

actual class DriverFactory(private val konteks: Context) {
    actual fun buatDriver(): SqlDriver =
        AndroidSqliteDriver(DatabaseLaporan.Schema, konteks, "laporkampus.db")
}
