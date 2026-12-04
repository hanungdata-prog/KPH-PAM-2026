package com.hanung.laporkampus.ui.form

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun KolomTeks(
    label: String,
    nilai: String,
    onUbah: (String) -> Unit,
    modifier: Modifier = Modifier,
    pesanGalat: String? = null,
    banyakBaris: Boolean = false,
) {
    OutlinedTextField(
        value = nilai,
        onValueChange = onUbah,
        label = { Text(label) },
        isError = pesanGalat != null,
        supportingText = pesanGalat?.let { { Text(it) } },
        singleLine = !banyakBaris,
        minLines = if (banyakBaris) 3 else 1,
        modifier = modifier.fillMaxWidth(),
    )
}
