package com.hanung.handson.p7.db

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import java.io.File
import java.util.Properties

actual class DatabaseDriverFactory {
    actual fun createDriver(): SqlDriver {
        val berkas = File(System.getProperty("user.home"), ".handson-p7.db")
        return JdbcSqliteDriver("jdbc:sqlite:${berkas.absolutePath}", Properties(), AppDatabase.Schema)
    }
}
