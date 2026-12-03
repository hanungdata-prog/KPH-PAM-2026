package com.hanung.laporkampus

import com.hanung.laporkampus.ai.AsistenGagal
import com.hanung.laporkampus.ai.AsistenLaporan
import com.hanung.laporkampus.data.DrafMemori
import com.hanung.laporkampus.data.PenyimpananDraf
import com.hanung.laporkampus.data.PenyimpananLaporan
import com.hanung.laporkampus.data.RepositoriLaporan
import com.hanung.laporkampus.data.lokal.DriverFactory
import com.hanung.laporkampus.di.dataModule
import com.hanung.laporkampus.di.uiModule
import com.hanung.laporkampus.ui.asisten.AsistenViewModel
import com.hanung.laporkampus.ui.form.FormLaporanViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.dsl.module
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertIs
import kotlin.test.assertNotNull

@OptIn(ExperimentalCoroutinesApi::class)
class ModulAplikasiTest {

    private val modulUji = module {
        single<RepositoriLaporan> { PenyimpananLaporan() }
        single<PenyimpananDraf> { DrafMemori() }
        single<AsistenLaporan> { AsistenGagal() }
    }

    @BeforeTest
    fun siapkan() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
    }

    @AfterTest
    fun bersihkan() {
        stopKoin()
        Dispatchers.resetMain()
    }

    @Test
    fun modulAsliBisaMembuatSemuaObjek() {
        val koin = startKoin { modules(dataModule(DriverFactory(berkas = null)), uiModule) }.koin

        assertNotNull(koin.get<RepositoriLaporan>())
        assertNotNull(koin.get<FormLaporanViewModel>())
    }

    @Test
    fun modulUjiMemakaiVersiPalsu() {
        val koin = startKoin { modules(uiModule, modulUji) }.koin

        assertIs<PenyimpananLaporan>(koin.get<RepositoriLaporan>())
        assertIs<AsistenGagal>(koin.get<AsistenLaporan>())
        assertNotNull(koin.get<AsistenViewModel>())
    }
}
