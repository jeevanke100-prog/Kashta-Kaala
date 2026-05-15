package com.example.security.kashtakaala.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculatorScreen(navController: NavController) {
    var length by remember { mutableStateOf("") }
    var width by remember { mutableStateOf("") }
    var thickness by remember { mutableStateOf("") }
    var rate by remember { mutableStateOf("") }
    var result by remember { mutableStateOf(0.0) }
    
    // Fix for locale warning: get locale from configuration
    val locale = LocalConfiguration.current.locales[0]

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Price Calculator") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Calculate Wood Price", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF4E342E))

            OutlinedTextField(
                value = length,
                onValueChange = { length = it },
                label = { Text("Length (inches)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = width,
                onValueChange = { width = it },
                label = { Text("Width (inches)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = thickness,
                onValueChange = { thickness = it },
                label = { Text("Thickness (inches)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = rate,
                onValueChange = { rate = it },
                label = { Text("Rate per Cubic Foot (₹)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    val l = length.toDoubleOrNull() ?: 0.0
                    val w = width.toDoubleOrNull() ?: 0.0
                    val t = thickness.toDoubleOrNull() ?: 0.0
                    val r = rate.toDoubleOrNull() ?: 0.0
                    
                    val cubicFeet = (l * w * t) / 1728.0
                    result = cubicFeet * r
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6D4C41))
            ) {
                Text("Calculate Total Price")
            }

            if (result > 0) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFD7CCC8))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Total Estimate", fontWeight = FontWeight.Bold, color = Color(0xFF4E342E))
                        Text("₹ ${String.format(locale, "%.2f", result)}",
                            fontSize = 24.sp, 
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF4E342E))
                    }
                }
            }
        }
    }
}
