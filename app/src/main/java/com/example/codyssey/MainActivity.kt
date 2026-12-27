package com.example.codyssey

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.codyssey.data.settings.ThemeMode
import com.example.codyssey.ui.CodysseyApp
import com.example.codyssey.ui.settings.ThemeViewModel
import com.example.codyssey.ui.theme.CodysseyTheme
import dagger.hilt.android.AndroidEntryPoint
import androidx.compose.runtime.getValue

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    // Activity-scoped ViewModel; Hilt provides it because of @AndroidEntryPoint
    private val themeViewModel: ThemeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val mode by themeViewModel.themeMode.collectAsStateWithLifecycle()

            val darkTheme = when (mode) {
                ThemeMode.System -> isSystemInDarkTheme()
                ThemeMode.Light -> false
                ThemeMode.Dark -> true
            }

            CodysseyTheme(darkTheme = darkTheme) {
                CodysseyApp()
            }
        }
    }
}
