package com.example.security.kashtakaala.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.security.kashtakaala.data.AppDatabase
import com.example.security.kashtakaala.data.models.MaterialEstimate
import com.example.security.kashtakaala.navigation.Routes
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PriceQuoteScreen(navController: NavController, quoteId: Int?) {
    val context = LocalContext.current
    var latestEstimate by remember { mutableStateOf<MaterialEstimate?>(null) }
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        val db = AppDatabase.getDatabase(context)
        // Checks Room DB locally since quotes inherently should work offline
        latestEstimate = db.estimateDao().getLatestEstimate()
        isLoading = false
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Price Quote", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF1E1E1E))
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF121212))
                .padding(padding)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
            } else if (latestEstimate == null) {
                // Not found locally
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF2B2B2B)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "No recent estimates found.",
                            style = MaterialTheme.typography.titleLarge.copy(color = Color.White)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(onClick = { navController.navigate(Routes.CATALOG) }) {
                            Text("Go to Catalog to Pick a Design")
                        }
                    }
                }
            } else {
                val est = latestEstimate!!
                // Realistic carpenter logic: different woods have drastically different rates!
                val materialRate = when {
                    est.woodType.contains("Teak", true) -> 450.0
                    est.woodType.contains("Mahogany", true) -> 350.0
                    est.woodType.contains("Oak", true) -> 280.0
                    est.woodType.contains("Pine", true) -> 120.0
                    est.woodType.contains("Plywood", true) -> 80.0
                    else -> 150.0
                }
                val materialCost = est.calculatedSqFt * materialRate
                
                // Labor rates vary depending on complexity of the item
                val laborRateMultiplier = when {
                    est.designId in listOf("1", "8", "4", "9") -> 0.65 // High complexity (Sofas, Cabinets)
                    est.designId in listOf("3", "7", "5", "10") -> 0.45 // Medium complexity (Tables, Lounge Chairs)
                    else -> 0.35 // Standard complexity (Beds, simple plains)
                }
                
                val laborCost = materialCost * laborRateMultiplier
                val subTotal = materialCost + laborCost
                val gst = subTotal * 0.18
                val total = subTotal + gst

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E1E)),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Text(
                            "Official Quote (Draft)",
                            style = MaterialTheme.typography.titleLarge.copy(color = Color.White, fontWeight = FontWeight.Bold)
                        )
                        Text(
                            "Based on: ${est.woodType} (${"%.1f".format(est.calculatedSqFt)} Sq.Ft)",
                            style = MaterialTheme.typography.bodyMedium.copy(color = Color.Cyan)
                        )
                        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = Color.DarkGray)

                        BillRow("Material Est. (@ ₹${materialRate.toInt()}/sqft)", "₹${"%.2f".format(materialCost)}")
                        BillRow("Labor Cost (approx)", "₹${"%.2f".format(laborCost)}")
                        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), color = Color.DarkGray)
                        
                        BillRow("Subtotal", "₹${"%.2f".format(subTotal)}")
                        BillRow("GST (18%)", "₹${"%.2f".format(gst)}")
                        
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Total Price", style = MaterialTheme.typography.headlineSmall.copy(color = Color.White, fontWeight = FontWeight.Bold))
                            Text("₹${"%.0f".format(total)}", style = MaterialTheme.typography.headlineSmall.copy(color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Button(
                        onClick = { /* Generate actual PDF Document Logic */ },
                        modifier = Modifier.weight(1f).height(56.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Filled.PictureAsPdf, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Save PDF")
                    }
                    Button(
                        onClick = { /* Android Share Intent logic */ },
                        modifier = Modifier.weight(1f).height(56.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Filled.Share, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Share")
                    }
                }
            }
        }
    }
}

@Composable
fun BillRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = MaterialTheme.typography.bodyLarge.copy(color = Color.LightGray))
        Text(value, style = MaterialTheme.typography.bodyLarge.copy(color = Color.White))
    }
}
