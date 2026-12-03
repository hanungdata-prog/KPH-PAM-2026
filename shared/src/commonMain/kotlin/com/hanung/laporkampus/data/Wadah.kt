package com.hanung.laporkampus.data

import com.hanung.laporkampus.data.jaringan.Api
import com.hanung.laporkampus.data.jaringan.buatClient
import com.hanung.laporkampus.data.lokal.DrafDatabase
import com.hanung.laporkampus.data.lokal.DriverFactory
import com.hanung.laporkampus.data.lokal.SumberLaporanOffline
import com.hanung.laporkampus.db.DatabaseLaporan

object Wadah {
    lateinit var repositori: RepositoriLaporan
        private set
    lateinit var draf: PenyimpananDraf
        private set

    fun siapkan(pabrik: DriverFactory) {
        if (::repositori.isInitialized) return
        val db = DatabaseLaporan(pabrik.buatDriver())
        repositori = SumberLaporanOffline(SumberLaporanJaringan(Api(buatClient())), db)
        draf = DrafDatabase(db)
    }

    fun pakai(repositoriBaru: RepositoriLaporan, drafBaru: PenyimpananDraf) {
        repositori = repositoriBaru
        draf = drafBaru
    }
}
