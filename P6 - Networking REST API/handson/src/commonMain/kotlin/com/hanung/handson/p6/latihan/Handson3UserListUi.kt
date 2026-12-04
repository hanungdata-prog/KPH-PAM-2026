package com.hanung.handson.p6.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@Composable
fun Handson3Screen() {
    val holder = remember { UserListStateHolder() }
    val state by holder.state.collectAsState()
    LaunchedEffect(Unit) { holder.load() }
    val scope = rememberCoroutineScope()

    Column(modifier = Modifier.padding(16.dp)) {
        when (val s = state) {
            UiState.Loading -> CircularProgressIndicator()
            is UiState.Success -> LazyColumn {
                items(s.users) { user ->
                    Column(modifier = Modifier.padding(vertical = 8.dp)) {
                        Text(user.name)
                        Text(user.email)
                    }
                }
            }
            is UiState.Error -> {
                Text(s.message)
                Button(onClick = { scope.launch { holder.load() } }) { Text("Coba Lagi") }
            }
        }
    }
}
