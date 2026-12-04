package com.hanung.laporkampus

import com.hanung.laporkampus.palsu.SumberResepPalsu
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class SumberResepPalsuTest {

    @Test
    fun cariResepBerhasilLaluGagalSaatOffline() = runTest {
        val sumber = SumberResepPalsu()

        val hasil = sumber.cari("telur")
        sumber.gagal = true

        assertEquals(listOf("Telur dadar kecap"), hasil.map { it.nama })
        assertFailsWith<Exception> { sumber.cari("telur") }
    }
}
