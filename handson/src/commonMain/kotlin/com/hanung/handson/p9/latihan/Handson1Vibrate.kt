package com.hanung.handson.p9.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.hanung.handson.p9.vibrate

@Composable
fun Handson1Screen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 1: Getar Perangkat (expect/actual)")
        Button(onClick = { vibrate() }) {
            Text("Getar!")
        }
        Text("Android dan iOS bergetar sungguhan. Desktop cuma menulis pesan ke console.")
    }
}
