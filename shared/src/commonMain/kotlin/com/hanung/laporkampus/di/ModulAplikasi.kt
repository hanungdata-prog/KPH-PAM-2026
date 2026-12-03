package com.hanung.laporkampus.di

import com.hanung.laporkampus.ai.AsistenGemini
import com.hanung.laporkampus.ai.AsistenLaporan
import com.hanung.laporkampus.ai.AsistenPalsu
import com.hanung.laporkampus.ai.GEMINI_API_KEY
import com.hanung.laporkampus.data.PenyimpananDraf
import com.hanung.laporkampus.data.RepositoriLaporan
import com.hanung.laporkampus.data.SumberLaporan
import com.hanung.laporkampus.data.SumberLaporanJaringan
import com.hanung.laporkampus.data.jaringan.Api
import com.hanung.laporkampus.data.jaringan.buatClient
import com.hanung.laporkampus.data.lokal.DrafDatabase
import com.hanung.laporkampus.data.lokal.DriverFactory
import com.hanung.laporkampus.data.lokal.SumberLaporanOffline
import com.hanung.laporkampus.db.DatabaseLaporan
import com.hanung.laporkampus.ui.asisten.AsistenViewModel
import com.hanung.laporkampus.ui.daftar.DaftarViewModel
import com.hanung.laporkampus.ui.detail.DetailViewModel
import com.hanung.laporkampus.ui.form.FormLaporanViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

fun dataModule(pabrik: DriverFactory): Module = module {
    single { DatabaseLaporan(pabrik.buatDriver()) }
    single { buatClient() }
    single { Api(get()) }
    single<SumberLaporan> { SumberLaporanJaringan(get()) }
    single<RepositoriLaporan> { SumberLaporanOffline(get(), get()) }
    single<PenyimpananDraf> { DrafDatabase(get()) }
    single<AsistenLaporan> {
        if (GEMINI_API_KEY.isBlank()) AsistenPalsu() else AsistenGemini(get(), GEMINI_API_KEY)
    }
}

val uiModule: Module = module {
    viewModelOf(::DaftarViewModel)
    viewModelOf(::FormLaporanViewModel)
    viewModelOf(::AsistenViewModel)
    viewModelOf(::DetailViewModel)
}
