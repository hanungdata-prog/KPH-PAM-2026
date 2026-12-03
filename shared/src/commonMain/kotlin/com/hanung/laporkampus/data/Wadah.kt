package com.hanung.laporkampus.data

import com.hanung.laporkampus.ai.AsistenGemini
import com.hanung.laporkampus.ai.AsistenLaporan
import com.hanung.laporkampus.ai.AsistenPalsu
import com.hanung.laporkampus.ai.GEMINI_API_KEY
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
    lateinit var asisten: AsistenLaporan
        private set

    fun siapkan(pabrik: DriverFactory) {
        if (::repositori.isInitialized) return
        val db = DatabaseLaporan(pabrik.buatDriver())
        val client = buatClient()
        repositori = SumberLaporanOffline(SumberLaporanJaringan(Api(client)), db)
        asisten = if (GEMINI_API_KEY.isBlank()) AsistenPalsu() else AsistenGemini(client, GEMINI_API_KEY)
        draf = DrafDatabase(db)
    }

    fun pakai(repositoriBaru: RepositoriLaporan, drafBaru: PenyimpananDraf, asistenBaru: AsistenLaporan) {
        repositori = repositoriBaru
        draf = drafBaru
        asisten = asistenBaru
    }
}
