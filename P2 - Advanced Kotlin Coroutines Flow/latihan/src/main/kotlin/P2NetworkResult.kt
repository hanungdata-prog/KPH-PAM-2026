sealed class NetworkResult {
    data object Loading : NetworkResult()
    data class Success(val data: String) : NetworkResult()
    data class Error(val message: String) : NetworkResult()
}

fun describe(result: NetworkResult): String = when (result) {
    is NetworkResult.Loading -> "Sedang memuat..."
    is NetworkResult.Success -> "Berhasil: ${result.data}"
    is NetworkResult.Error -> "Gagal: ${result.message}"
}

fun latihanNetworkResult() {
    println(describe(NetworkResult.Loading))
    println(describe(NetworkResult.Success("Data pengguna berhasil diambil")))
    println(describe(NetworkResult.Error("Koneksi terputus")))
}
