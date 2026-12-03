package com.hanung.laporkampus.kelompok

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import kotlinx.serialization.Serializable

@Serializable
data class MealDto(
    val idMeal: String,
    val strMeal: String,
    val strCategory: String? = null,
    val strArea: String? = null,
    val strInstructions: String? = null,
    val strMealThumb: String? = null,
)

@Serializable
data class ResponsMeal(val meals: List<MealDto>? = null)

fun MealDto.keResep(): Resep = Resep(
    id = idMeal.toIntOrNull() ?: 0,
    nama = strMeal,
    bahan = emptyList(),
    langkah = strInstructions.orEmpty().split("\r\n", "\n").filter { it.isNotBlank() },
    perkiraanBiaya = 0,
    lamaMasakMenit = 0,
    fotoUrl = strMealThumb,
    catatan = listOfNotNull(strCategory, strArea).joinToString(", ").ifBlank { null },
)

const val ALAMAT_API_RESEP = "https://www.themealdb.com/api/json/v1/1"

class ApiResep(private val client: HttpClient) {
    suspend fun cari(nama: String): List<MealDto> =
        client.get("$ALAMAT_API_RESEP/search.php") { parameter("s", nama) }.body<ResponsMeal>().meals.orEmpty()
}

interface SumberResep {
    suspend fun cari(nama: String): List<Resep>
}

class SumberResepJaringan(private val api: ApiResep) : SumberResep {
    override suspend fun cari(nama: String): List<Resep> = api.cari(nama).map { it.keResep() }
}
