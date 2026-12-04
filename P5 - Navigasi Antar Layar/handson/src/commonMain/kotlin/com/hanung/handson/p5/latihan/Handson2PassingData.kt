package com.hanung.handson.p5.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable

@Serializable
object RuteDaftarItem

@Serializable
data class RuteDetailItem(val itemId: Int)

private data class Item(val id: Int, val nama: String)

private val daftarItem = listOf(
    Item(1, "Buku Kotlin"),
    Item(2, "Laptop"),
    Item(3, "Headphone"),
)

@Composable
fun Handson2Screen() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = RuteDaftarItem) {
        composable<RuteDaftarItem> { HomeListScreen(navController) }
        composable<RuteDetailItem> { backStackEntry ->
            val rute = backStackEntry.toRoute<RuteDetailItem>()
            DetailItemScreen(navController, rute.itemId)
        }
    }
}

@Composable
private fun HomeListScreen(navController: NavHostController) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Daftar Item")
        Spacer(modifier = Modifier.height(8.dp))
        daftarItem.forEach { item ->
            Button(onClick = { navController.navigate(RuteDetailItem(item.id)) }) {
                Text(item.nama)
            }
            Spacer(modifier = Modifier.height(4.dp))
        }
    }
}

@Composable
private fun DetailItemScreen(navController: NavHostController, itemId: Int) {
    val item = daftarItem.find { it.id == itemId }
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Detail Item")
        Spacer(modifier = Modifier.height(8.dp))
        Text("ID: $itemId")
        Text("Nama: ${item?.nama ?: "(tidak ditemukan)"}")
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { navController.popBackStack() }) {
            Text("< Kembali")
        }
    }
}
