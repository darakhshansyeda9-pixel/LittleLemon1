package com.example.littlelemon

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.*

val Green = Color(0xFF495E57)
val Yellow = Color(0xFFF4CE14)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("user", Context.MODE_PRIVATE)
        setContent {
            MaterialTheme(colorScheme = lightColorScheme(primary = Green)) {
                Surface(Modifier.fillMaxSize(), color = Color.White) {
                    val nav = rememberNavController()
                    val start = remember { if (prefs.contains("email")) "home" else "onboarding" }
                    NavHost(nav, start, Modifier.safeDrawingPadding()) {
                        composable("onboarding") {
                            Onboarding(prefs) {
                                nav.navigate("home") { popUpTo("onboarding") { inclusive = true } }
                            }
                        }
                        composable("home") { Home { nav.navigate("profile") } }
                        composable("profile") {
                            Profile(prefs, onBack = { nav.popBackStack() }) {
                                prefs.edit().clear().apply()
                                nav.navigate("onboarding") { popUpTo(0) }
                            }
                        }
                    }
                }
            }
        }
    }
}
