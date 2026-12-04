package com.hanung.laporkampus.navigasi

import kotlinx.serialization.Serializable

@Serializable
data object RuteBeranda

@Serializable
data object RuteRiwayat

@Serializable
data object RuteProfil

@Serializable
data object RuteForm

@Serializable
data class RuteDetail(val id: Int)

@Serializable
data object RuteAsisten
