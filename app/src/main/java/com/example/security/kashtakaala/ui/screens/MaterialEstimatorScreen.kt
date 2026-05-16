package com.example.security.kashtakaala.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.security.kashtakaala.data.AppDatabase
import com.example.security.kashtakaala.data.models.MaterialEstimate
import com.example.security.kashtakaala.navigation.Routes
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MaterialEstimatorScreen(navController: NavController, initialDesignId: String?) {
    var lengthStr by remember { mutableStateOf("") }
    var widthStr by remember { mutableStateOf("") }
    var heightStr by remember { mutableStateOf("") }
    var woodType by remember { mutableStateOf("Teak Wood") }

    var calculatedSqFt by remember { mutableStateOf(0.0) }
    var isCalculated by remember { mutableStateOf(false) }

    // Wood Type dropdown state
    var expanded by remember { mutableStateOf(false) }
    val woodOptions = listOf("Teak Wood", "Oak Wood", "Pine Wood", "Mahogany", "Plywood")

    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    // If navigated from a specific design, auto-fill dimensions based on furniture type!
    LaunchedEffect(initialDesignId) {
        if (initialDesignId != null) {
            when (initialDesignId) {
                "1", "8" -> { lengthStr = "84"; widthStr = "36"; heightStr = "36" } // Sofas
                "2", "6" -> { lengthStr = "80"; widthStr = "60"; heightStr = "20" } // Beds
                "3", "7" -> { lengthStr = "72"; widthStr = "40"; heightStr = "30" } // Tables
                "4", "9" -> { lengthStr = "36"; widthStr = "24"; heightStr = "72" } // Cabinets
                "5", "10" -> { lengthStr = "30"; widthStr = "32"; heightStr = "40" } // Chairs
                else -> { lengthStr = "72"; widthStr = "36"; heightStr = "30" }
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Material Estimator", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF1E1E1E))
            )
        }
    ) { padding ->
        val scrollState = rememberScrollState()
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF121212))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(padding)
                    .padding(24.dp)
                    .verticalScroll(scrollState),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
            if (initialDesignId != null) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF2B2B2B))
                ) {
                    Text(
                        "Auto-filled for Design ID: $initialDesignId",
                        color = Color.LightGray,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }

            Text("Enter Dimensions (in inches)", style = MaterialTheme.typography.titleMedium.copy(color = Color.White))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = lengthStr,
                    onValueChange = { lengthStr = it },
                    label = { Text("Length") },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White, unfocusedTextColor = Color.White,
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = Color.Gray
                    )
                )
                OutlinedTextField(
                    value = widthStr,
                    onValueChange = { widthStr = it },
                    label = { Text("Width") },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White, unfocusedTextColor = Color.White,
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = Color.Gray
                    )
                )
            }
            OutlinedTextField(
                value = heightStr,
                onValueChange = { heightStr = it },
                label = { Text("Height") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White, unfocusedTextColor = Color.White,
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = Color.Gray
                )
            )

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = woodType,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Wood Type") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier.menuAnchor().fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White, unfocusedTextColor = Color.White,
                        focusedBorderColor = MaterialTheme.colorScheme.primary, unfocusedBorderColor = Color.Gray
                    )
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    woodOptions.forEach { selectionOption ->
                        DropdownMenuItem(
                            text = { Text(selectionOption) },
                            onClick = {
                                woodType = selectionOption
                                expanded = false
                            }
                        )
                    }
                }
            }

            Button(
                onClick = {
                    val l = lengthStr.toDoubleOrNull() ?: 0.0
                    val w = widthStr.toDoubleOrNull() ?: 0.0
                    val h = heightStr.toDoubleOrNull() ?: 0.0
                    // Rough surface area in sq ft = 2(lw+lh+wh)/144
                    calculatedSqFt = (2 * (l*w + l*h + w*h)) / 144.0
                    isCalculated = true
                },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Calculate Estimate", fontSize = MaterialTheme.typography.titleMedium.fontSize)
            }

            if (isCalculated) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            "Estimated Wood Required:", 
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            "%.2f Sq. Feet".format(calculatedSqFt),
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.fillMaxWidth()) {
                    OutlinedButton(
                        onClick = {
                            coroutineScope.launch {
                                val est = MaterialEstimate(
                                    designId = initialDesignId,
                                    designName = "Design #$initialDesignId",
                                    length = lengthStr.toDoubleOrNull() ?: 0.0,
                                    width = widthStr.toDoubleOrNull() ?: 0.0,
                                    height = heightStr.toDoubleOrNull() ?: 0.0,
                                    woodType = woodType,
                                    calculatedSqFt = calculatedSqFt
                                )
                                val db = AppDatabase.getDatabase(context)
                                db.estimateDao().insertEstimate(est)
                                Toast.makeText(context, "Saved to Room Database!", Toast.LENGTH_SHORT).show()
                            }
                        },
                        modifier = Modifier.weight(1f).height(50.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Save Estimate")
                    }
                    Button(
                        onClick = { 
                            navController.navigate(Routes.createQuoteRoute(999)) // Simulated quote ID
                        },
                        modifier = Modifier.weight(1f).height(50.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Price Quote")
                    }
                }
            }
            }
        }
    }
}
