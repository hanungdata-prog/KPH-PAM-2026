package com.hanung.laporkampus.ai

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.coroutines.delay
import kotlinx.serialization.json.Json

interface AsistenLaporan {
    suspend fun sarankan(judul: String, deskripsi: String): Result<SaranLaporan>
}

class AsistenPalsu : AsistenLaporan {
    override suspend fun sarankan(judul: String, deskripsi: String): Result<SaranLaporan> {
        delay(800)
        val teks = "$judul $deskripsi".lowercase()
        val kategori = when {
            listOf("lampu", "listrik", "stop kontak", "ac").any { it in teks } -> "Listrik"
            listOf("keran", "air", "bocor", "toilet").any { it in teks } -> "Air"
            listOf("wifi", "internet", "jaringan").any { it in teks } -> "Jaringan"
            else -> "Lainnya"
        }
        val urgensi = if (listOf("percikan", "api", "asap", "kesetrum").any { it in teks }) "Tinggi" else "Sedang"
        return Result.success(SaranLaporan(kategori, urgensi, "Tebakan dari kata kunci pada laporan"))
    }
}

class AsistenGagal : AsistenLaporan {
    override suspend fun sarankan(judul: String, deskripsi: String): Result<SaranLaporan> =
        Result.failure(IllegalStateException("Asisten sedang tidak tersedia"))
}

class AsistenGemini(
    private val client: HttpClient,
    private val kunci: String,
    private val model: String = "gemini-2.5-flash",
) : AsistenLaporan {

    private val json = Json { ignoreUnknownKeys = true }

    override suspend fun sarankan(judul: String, deskripsi: String): Result<SaranLaporan> = runCatching {
        val respons: GeminiRespons = client.post("https://generativelanguage.googleapis.com/v1beta/models/$model:generateContent") {
            header("x-goog-api-key", kunci)
            contentType(ContentType.Application.Json)
            setBody(GeminiPermintaan(contents = listOf(Konten(parts = listOf(Bagian(susunPrompt(judul, deskripsi)))))))
        }.body()
        val teks = respons.candidates.firstOrNull()?.content?.parts?.firstOrNull()?.text
            ?: error("Gemini tidak memberi jawaban")
        json.decodeFromString<SaranLaporan>(teks)
    }
}
