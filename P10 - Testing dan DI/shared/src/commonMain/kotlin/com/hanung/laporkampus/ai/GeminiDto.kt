package com.hanung.laporkampus.ai

import kotlinx.serialization.Serializable

@Serializable
data class SaranLaporan(
    val kategori: String,
    val urgensi: String,
    val alasan: String,
)

@Serializable
data class Skema(
    val type: String,
    val properties: Map<String, Skema>? = null,
    val required: List<String>? = null,
    val enum: List<String>? = null,
    val description: String? = null,
)

val SKEMA_SARAN = Skema(
    type = "OBJECT",
    properties = mapOf(
        "kategori" to Skema(
            type = "STRING",
            enum = listOf("Listrik", "Air", "Bangunan", "Kebersihan", "Jaringan", "Lainnya"),
        ),
        "urgensi" to Skema(type = "STRING", enum = listOf("Rendah", "Sedang", "Tinggi")),
        "alasan" to Skema(type = "STRING", description = "Alasan singkat dalam satu kalimat"),
    ),
    required = listOf("kategori", "urgensi", "alasan"),
)

@Serializable
data class Bagian(val text: String)

@Serializable
data class Konten(val parts: List<Bagian>, val role: String = "user")

@Serializable
data class KonfigurasiGenerasi(
    val responseMimeType: String = "application/json",
    val responseSchema: Skema = SKEMA_SARAN,
    val temperature: Double = 0.2,
)

@Serializable
data class GeminiPermintaan(
    val contents: List<Konten>,
    val generationConfig: KonfigurasiGenerasi = KonfigurasiGenerasi(),
)

@Serializable
data class Kandidat(val content: Konten? = null)

@Serializable
data class GeminiRespons(val candidates: List<Kandidat> = emptyList())
