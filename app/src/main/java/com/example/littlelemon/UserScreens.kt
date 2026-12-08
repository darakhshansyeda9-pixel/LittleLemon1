package com.example.littlelemon

import android.content.SharedPreferences
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Logo(modifier: Modifier = Modifier) = Text(
    "🍋 LITTLE LEMON", modifier.fillMaxWidth().padding(20.dp),
    color = Green, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center
)

@Composable
fun YellowButton(label: String, onClick: () -> Unit) = Button(
    onClick, Modifier.fillMaxWidth().padding(16.dp),
    colors = ButtonDefaults.buttonColors(containerColor = Yellow, contentColor = Color.Black)
) { Text(label) }

@Composable
fun Field(label: String, value: String, readOnly: Boolean = false, onChange: (String) -> Unit = {}) =
    OutlinedTextField(
        value, onChange, Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
        label = { Text(label) }, singleLine = true, readOnly = readOnly
    )

@Composable
fun Heading() = Text("Personal information", Modifier.padding(16.dp), fontWeight = FontWeight.Bold)

@Composable
fun Onboarding(prefs: SharedPreferences, onDone: () -> Unit) {
    var first by rememberSaveable { mutableStateOf("") }
    var last by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var error by rememberSaveable { mutableStateOf("") }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Logo()
        Box(Modifier.fillMaxWidth().background(Green).padding(32.dp), Alignment.Center) {
            Text("Let's get to know you", color = Color.White, fontSize = 24.sp)
        }
        Heading()
        Field("First name", first) { first = it }
        Field("Last name", last) { last = it }
        Field("Email", email) { email = it }
        if (error.isNotEmpty()) Text(error, Modifier.padding(16.dp), color = Color.Red)
        YellowButton("Register") {
            if (first.isBlank() || last.isBlank() || !email.contains("@")) {
                error = "Registration unsuccessful. Enter all fields and a valid email."
            } else {
                prefs.edit().putString("first", first.trim()).putString("last", last.trim())
                    .putString("email", email.trim()).apply()
                onDone()
            }
        }
    }
}

@Composable
fun Profile(prefs: SharedPreferences, onBack: () -> Unit, onLogout: () -> Unit) {
    // Read once so the fields don't flash empty while leaving the screen
    val first = remember { prefs.getString("first", "").orEmpty() }
    val last = remember { prefs.getString("last", "").orEmpty() }
    val email = remember { prefs.getString("email", "").orEmpty() }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        TextButton(onBack) { Text("← Back") }
        Logo()
        Heading()
        Field("First name", first, readOnly = true)
        Field("Last name", last, readOnly = true)
        Field("Email", email, readOnly = true)
        Spacer(Modifier.height(48.dp))
        YellowButton("Log out", onLogout)
    }
}
