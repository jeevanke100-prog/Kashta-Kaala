package com.example.security.kashtakaala

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.security.kashtakaala.navigation.AppNavigation
import com.example.security.kashtakaala.ui.theme.KashtaKaalaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KashtaKaalaTheme {
                AppNavigation()
            }
        }
    }
}
