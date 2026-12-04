package com.hanung.laporkampus.data.lokal

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import com.hanung.laporkampus.db.DatabaseLaporan
import java.io.File
import java.util.Properties

actual class DriverFactory(private val berkas: File? = File(System.getProperty("user.home"), ".laporkampus/laporkampus.db")) {
    actual fun buatDriver(): SqlDriver {
        if (berkas == null) {
            return JdbcSqliteDriver(JdbcSqliteDriver.IN_MEMORY).also { DatabaseLaporan.Schema.create(it) }
        }
        berkas.parentFile?.mkdirs()
        return JdbcSqliteDriver("jdbc:sqlite:${berkas.absolutePath}", Properties(), DatabaseLaporan.Schema)
    }
}
