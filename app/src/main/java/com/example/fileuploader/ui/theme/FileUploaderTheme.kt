package com.example.fileuploader.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val POCColorScheme = lightColorScheme(
    primary = Color(0xFF2457C5),
    onPrimary = Color.White,
    secondary = Color(0xFF526179),
    tertiary = Color(0xFF237A45),
    onTertiary = Color.White,
    error = Color(0xFFBA1A1A),
)

@Composable
fun FileUploaderTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = POCColorScheme,
        content = content,
    )
}
