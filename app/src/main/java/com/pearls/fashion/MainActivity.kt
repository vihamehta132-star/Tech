package com.pearls.fashion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.pearls.fashion.ui.screens.PearlsHomeScreen
import com.pearls.fashion.ui.theme.PearlsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PearlsTheme {
                PearlsHomeScreen()
            }
        }
    }
}
