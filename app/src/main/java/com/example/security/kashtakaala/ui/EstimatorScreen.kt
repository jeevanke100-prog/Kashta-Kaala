package com.example.security.kashtakaala.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Straighten
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import java.util.Locale

data class WoodType(
    val name: String,
    val price: Int,
    val wastage: Int
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EstimatorScreen(navController: NavController) {
    var isInches by remember { mutableStateOf(true) }
    var length by remember { mutableStateOf("0") }
    var width by remember { mutableStateOf("0") }
    var thickness by remember { mutableStateOf("0") }
    
    val woodTypes = listOf(
        WoodType("Teak Wood", 2500, 15),
        WoodType("Oak Wood", 1800, 12),
        WoodType("Mango Wood", 900, 20),
        WoodType("Walnut Wood", 3200, 10)
    )
    
    var selectedWood by remember { mutableStateOf(woodTypes[0]) }
    val locale = LocalConfiguration.current.locales[0]

    // Calculations
    val l = length.toDoubleOrNull() ?: 0.0
    val w = width.toDoubleOrNull() ?: 0.0
    val t = thickness.toDoubleOrNull() ?: 0.0
    
    val exactVolume = if (isInches) {
        (l * w * t) / 1728.0
    } else {
        l * w * t
    }
    
    val volumeWithWastage = exactVolume * (1 + selectedWood.wastage / 100.0)
    val estimatedCost = volumeWithWastage * selectedWood.price

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        "Material Estimator", 
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Medium
                    ) 
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                actions = {
                    IconButton(onClick = {
                        length = "0"
                        width = "0"
                        thickness = "0"
                    }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Reset", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF2D1E1A))
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF2D1E1A))
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            // Main Input Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(32.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    // Unit Toggle
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color(0xFFF5F0EE))
                    ) {
                        Row(modifier = Modifier.fillMaxSize()) {
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight()
                                    .padding(4.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(if (isInches) Color(0xFF2D1E1A) else Color.Transparent)
                                    .clickable { isInches = true },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    "Inches",
                                    color = if (isInches) Color.White else Color.Gray,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight()
                                    .padding(4.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(if (!isInches) Color(0xFF2D1E1A) else Color.Transparent)
                                    .clickable { isInches = false },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    "Feet",
                                    color = if (!isInches) Color.White else Color.Gray,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Inputs Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        InputBox("LENGTH", length, if (isInches) "IN" else "FT", Modifier.weight(1f)) { length = it }
                        InputBox("WIDTH", width, if (isInches) "IN" else "FT", Modifier.weight(1f)) { width = it }
                        InputBox("THICKNESS", thickness, if (isInches) "IN" else "FT", Modifier.weight(1f)) { thickness = it }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        "WOOD TYPE",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF8D6E63)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Wood Types Grid
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            WoodTypeCard(woodTypes[0], selectedWood == woodTypes[0], Modifier.weight(1f)) { selectedWood = woodTypes[0] }
                            WoodTypeCard(woodTypes[1], selectedWood == woodTypes[1], Modifier.weight(1f)) { selectedWood = woodTypes[1] }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            WoodTypeCard(woodTypes[2], selectedWood == woodTypes[2], Modifier.weight(1f)) { selectedWood = woodTypes[2] }
                            WoodTypeCard(woodTypes[3], selectedWood == woodTypes[3], Modifier.weight(1f)) { selectedWood = woodTypes[3] }
                        }
                    }
                }
            }

            // Calculation Summary Section
            Column(modifier = Modifier.padding(24.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xFF4E342E)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Straighten, contentDescription = null, tint = Color.White)
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(
                            "Calculation Summary",
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "BASED ON ${selectedWood.name.uppercase()}",
                            color = Color.Gray,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Row(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("EXACT VOLUME", color = Color.Gray, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Row(verticalAlignment = Alignment.Bottom) {
                            Text(
                                String.format(locale, "%.2f", exactVolume),
                                color = Color.White,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Cu. Ft", color = Color.Gray, fontSize = 14.sp, modifier = Modifier.padding(bottom = 4.dp))
                        }
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text("WITH ${selectedWood.wastage}% WASTAGE", color = Color.Gray, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Row(verticalAlignment = Alignment.Bottom) {
                            Text(
                                String.format(locale, "%.2f", volumeWithWastage),
                                color = Color.White,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Cu. Ft", color = Color.Gray, fontSize = 14.sp, modifier = Modifier.padding(bottom = 4.dp))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Material Cost Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF3E2723))
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                "EST. MATERIAL COST",
                                color = Color.Gray,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(Icons.Default.Info, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(16.dp))
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(verticalAlignment = Alignment.Bottom) {
                            Text(
                                "₹${Math.round(estimatedCost)}",
                                color = Color.White,
                                fontSize = 36.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Roughly", color = Color.Gray, fontSize = 16.sp, modifier = Modifier.padding(bottom = 6.dp))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = { 
                        navController.navigate("quote/${estimatedCost.toFloat()}/${selectedWood.name}")
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(64.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White)
                ) {
                    Text(
                        "Create Price Quote",
                        color = Color.Black,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun InputBox(label: String, value: String, unit: String, modifier: Modifier = Modifier, onValueChange: (String) -> Unit) {
    Column(modifier = modifier) {
        Text(
            label,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Gray,
            modifier = Modifier.padding(start = 4.dp, bottom = 4.dp)
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color(0xFFF5F0EE))
                .padding(12.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                androidx.compose.foundation.text.BasicTextField(
                    value = value,
                    onValueChange = { if (it.isEmpty() || it.toDoubleOrNull() != null) onValueChange(it) },
                    textStyle = androidx.compose.ui.text.TextStyle(
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    ),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.width(IntrinsicSize.Min)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(unit, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
            }
        }
    }
}

@Composable
fun WoodTypeCard(wood: WoodType, isSelected: Boolean, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Card(
        modifier = modifier
            .height(110.dp)
            .clickable { onClick() }
            .border(
                width = if (isSelected) 2.dp else 1.dp,
                color = if (isSelected) Color.Black else Color(0xFFE0E0E0),
                shape = RoundedCornerShape(20.dp)
            ),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) Color(0xFFF5F0EE) else Color.White
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(wood.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text("₹${wood.price}/ft³ • +${wood.wastage}%", fontSize = 11.sp, color = Color.Gray)
            Text("waste", fontSize = 11.sp, color = Color.Gray)
        }
    }
}
