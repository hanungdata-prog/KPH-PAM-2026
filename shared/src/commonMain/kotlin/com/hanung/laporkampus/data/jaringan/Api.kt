package com.hanung.laporkampus.data.jaringan

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.plugins.ServerResponseException
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.ContentConvertException
import io.ktor.serialization.kotlinx.json.json
import kotlinx.io.IOException
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json

const val ALAMAT_API = "https://jsonplaceholder.typicode.com"

fun buatClient(): HttpClient = HttpClient {
    expectSuccess = true
    install(ContentNegotiation) {
        json(
            Json {
                ignoreUnknownKeys = true
                explicitNulls = false
                encodeDefaults = true
            },
        )
    }
    install(HttpTimeout) {
        requestTimeoutMillis = 30_000
    }
}

class Api(private val client: HttpClient) {

    suspend fun ambilSemua(): List<LaporanDto> =
        client.get("$ALAMAT_API/posts") { parameter("_limit", 20) }.body()

    suspend fun ambilSatu(id: Int): LaporanDto =
        client.get("$ALAMAT_API/posts/$id").body()

    suspend fun kirim(laporan: LaporanDto): LaporanDto =
        client.post("$ALAMAT_API/posts") {
            contentType(ContentType.Application.Json)
            setBody(laporan)
        }.body()
}

fun artiStatus(kode: Int): String = when (kode) {
    in 200..299 -> "Berhasil"
    in 300..399 -> "Dialihkan ke alamat lain"
    in 400..499 -> "Permintaan salah atau data tidak ada"
    in 500..599 -> "Server sedang bermasalah"
    else -> "Kode tidak dikenal"
}

fun pesanUntuk(galat: Throwable): String = when (galat) {
    is ClientRequestException -> "${artiStatus(galat.response.status.value)} (${galat.response.status.value})"
    is ServerResponseException -> "${artiStatus(galat.response.status.value)} (${galat.response.status.value})"
    is HttpRequestTimeoutException -> "Server terlalu lama menjawab, coba lagi"
    is ContentConvertException, is SerializationException -> "Format data dari server tidak sesuai"
    is IOException -> "Tidak ada koneksi internet"
    else -> "Terjadi kesalahan: ${galat.message ?: "tidak diketahui"}"
}
