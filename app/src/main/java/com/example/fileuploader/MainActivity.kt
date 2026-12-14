package com.example.fileuploader

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.fileuploader.navigation.AppNavigation
import com.example.fileuploader.ui.theme.FileUploaderTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            FileUploaderTheme {
                AppNavigation()
            }
        }
    }
}
