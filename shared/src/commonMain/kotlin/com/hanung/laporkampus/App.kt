package com.hanung.laporkampus

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.hanung.laporkampus.data.Wadah
import com.hanung.laporkampus.ui.daftar.DaftarViewModel
import com.hanung.laporkampus.navigasi.RuteAsisten
import com.hanung.laporkampus.navigasi.RuteBeranda
import com.hanung.laporkampus.navigasi.RuteDetail
import com.hanung.laporkampus.navigasi.RuteForm
import com.hanung.laporkampus.navigasi.RuteProfil
import com.hanung.laporkampus.navigasi.RuteRiwayat
import com.hanung.laporkampus.navigasi.pindahTab
import com.hanung.laporkampus.ui.LayarProfil
import com.hanung.laporkampus.ui.asisten.AsistenViewModel
import com.hanung.laporkampus.ui.asisten.LayarAsisten
import com.hanung.laporkampus.ui.LayarRiwayat
import com.hanung.laporkampus.ui.LayarUtama
import com.hanung.laporkampus.ui.detail.DetailViewModel
import com.hanung.laporkampus.ui.detail.LayarDetail
import com.hanung.laporkampus.ui.form.FormLaporanScreen
import com.hanung.laporkampus.ui.form.FormLaporanViewModel

private data class Tab(val label: String, val simbol: String, val rute: Any)

private val daftarTab = listOf(
    Tab("Beranda", "🏠", RuteBeranda),
    Tab("Riwayat", "📋", RuteRiwayat),
    Tab("Asisten", "🤖", RuteAsisten),
    Tab("Profil", "👤", RuteProfil),
)

@Composable
fun App() {
    MaterialTheme {
        val nav = rememberNavController()
        val entri by nav.currentBackStackEntryAsState()
        val tujuan = entri?.destination
        val aliranDaftar = remember { Wadah.repositori.pantauSemua() }
        val daftar by aliranDaftar.collectAsStateWithLifecycle(emptyList())
        val diTab = daftarTab.any { tab -> tujuan?.hasRoute(tab.rute::class) == true }

        Scaffold(
            bottomBar = {
                if (diTab) {
                    NavigationBar {
                        daftarTab.forEach { tab ->
                            NavigationBarItem(
                                selected = tujuan?.hasRoute(tab.rute::class) == true,
                                onClick = { pindahTab(nav, tab.rute) },
                                icon = { Text(tab.simbol) },
                                label = { Text(tab.label) },
                            )
                        }
                    }
                }
            },
            floatingActionButton = {
                if (tujuan?.hasRoute(RuteBeranda::class) == true) {
                    ExtendedFloatingActionButton(onClick = { nav.navigate(RuteForm) }) { Text("Buat Laporan") }
                }
            },
        ) { jarak ->
            NavHost(
                navController = nav,
                startDestination = RuteBeranda,
                modifier = Modifier.padding(jarak),
            ) {
                composable<RuteBeranda> {
                    val daftarViewModel = viewModel { DaftarViewModel(Wadah.repositori) }
                    val state by daftarViewModel.state.collectAsStateWithLifecycle()
                    LayarUtama(
                        state = state,
                        onKlikLaporan = { nav.navigate(RuteDetail(it.id)) },
                        onCobaLagi = daftarViewModel::muat,
                    )
                }
                composable<RuteRiwayat> {
                    LayarRiwayat(daftar = daftar, onKlikLaporan = { nav.navigate(RuteDetail(it.id)) })
                }
                composable<RuteAsisten> {
                    val asistenViewModel = viewModel { AsistenViewModel(Wadah.asisten) }
                    LayarAsisten(viewModel = asistenViewModel)
                }
                composable<RuteProfil> {
                    LayarProfil()
                }
                composable<RuteForm> {
                    val formViewModel = viewModel { FormLaporanViewModel(Wadah.repositori, Wadah.draf) }
                    FormLaporanScreen(
                        viewModel = formViewModel,
                        onBatal = { nav.popBackStack() },
                        selesai = { nav.popBackStack() },
                    )
                }
                composable<RuteDetail> { entriDetail ->
                    val rute = entriDetail.toRoute<RuteDetail>()
                    val detailViewModel = viewModel(key = "detail-${rute.id}") {
                        DetailViewModel(rute.id, Wadah.repositori)
                    }
                    LayarDetail(viewModel = detailViewModel, onKembali = { nav.popBackStack() })
                }
            }
        }
    }
}
