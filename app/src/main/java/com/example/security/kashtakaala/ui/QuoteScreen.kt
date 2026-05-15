package com.example.security.kashtakaala.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import java.util.Locale

data class QuoteItem(
    val description: String,
    val cost: Double
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuoteScreen(navController: NavController, initialEstimate: Double = 0.0, woodName: String = "") {
    var description by remember { mutableStateOf("") }
    var costInput by remember { mutableStateOf("") }
    
    val quoteItems = remember { 
        mutableStateListOf<QuoteItem>().apply {
            if (initialEstimate > 0) {
                add(QuoteItem("$woodName Estimate", initialEstimate))
            }
        }
    }

    val subtotal = quoteItems.sumOf { it.cost }
    val tax = subtotal * 0.12
    val total = subtotal + tax
    
    val locale = LocalConfiguration.current.locales[0]

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Text("Price Quote", fontSize = 28.sp, fontWeight = FontWeight.Normal, color = Color(0xFF4E342E))
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { /* History */ }) {
                        Icon(Icons.Default.History, contentDescription = "History")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color(0xFFFBF9F7))
                .verticalScroll(rememberScrollState())
        ) {
            // Add Line Item Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                shape = RoundedCornerShape(32.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text(
                        "ADD LINE ITEM",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFC6A664),
                        letterSpacing = 1.sp
                    )
                    
                    Spacer(modifier = Modifier.height(20.dp))

                    QuoteInputBox(
                        value = description,
                        onValueChange = { description = it },
                        placeholder = "Description (e.g. Hardware)"
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    QuoteInputBox(
                        value = costInput,
                        onValueChange = { costInput = it },
                        placeholder = "Cost",
                        isCurrency = true,
                        keyboardType = KeyboardType.Number
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = {
                            val cost = costInput.toDoubleOrNull() ?: 0.0
                            if (description.isNotEmpty() && cost > 0) {
                                quoteItems.add(QuoteItem(description, cost))
                                description = ""
                                costInput = ""
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(64.dp),
                        shape = RoundedCornerShape(20.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2D1E1A))
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Add, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Add to Quote", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // Quote Header Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp))
                    .background(Color(0xFF2D1E1A))
                    .padding(24.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color(0xFF3E2D28)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Handyman, contentDescription = null, tint = Color.White, modifier = Modifier.size(28.dp))
                    }
                    
                    Icon(Icons.AutoMirrored.Filled.ReceiptLong, contentDescription = null, tint = Color.Gray.copy(alpha = 0.5f), modifier = Modifier.size(32.dp))
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column {
                        Text("GENERATED BY", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                        Text("Kashta-Kala", fontSize = 22.sp, fontWeight = FontWeight.Normal, color = Color.White)
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text("QUOTE DATE", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                        Text("5/5/2026", fontSize = 22.sp, fontWeight = FontWeight.Normal, color = Color.White)
                    }
                }
            }

            // Items List & Totals Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(24.dp)
            ) {
                quoteItems.forEach { item ->
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(item.description, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2D1E1A))
                            Text("LINE ITEM", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                        }
                        Text("₹${String.format(locale, "%,.1f", item.cost)}", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2D1E1A))
                    }
                }

                HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), thickness = 1.dp, color = Color(0xFFF0F0F0))

                SummaryRow("SUBTOTAL", subtotal, locale)
                SummaryRow("TAX (12% GST)", tax, locale)

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Rough Cost", fontSize = 28.sp, fontWeight = FontWeight.Normal, color = Color(0xFF2D1E1A))
                        Text("Estimate", fontSize = 28.sp, fontWeight = FontWeight.Normal, color = Color(0xFF2D1E1A))
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("₹", fontSize = 24.sp, fontWeight = FontWeight.Normal, color = Color(0xFF2D1E1A), modifier = Modifier.padding(top = 8.dp))
                        Text(
                            String.format(locale, "%,d", total.toInt()),
                            fontSize = 44.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF2D1E1A)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Button(
                        onClick = { /* Save */ },
                        modifier = Modifier.weight(1f).height(64.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF0EAE6))
                    ) {
                        Icon(Icons.Default.Save, contentDescription = null, tint = Color.Black)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Save Quote", color = Color.Black, fontWeight = FontWeight.Bold)
                    }
                    Button(
                        onClick = { /* Send */ },
                        modifier = Modifier.weight(1.2f).height(64.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2D1E1A))
                    ) {
                        Icon(Icons.Default.Share, contentDescription = null, tint = Color.White)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Send to Customer", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
                
                Spacer(modifier = Modifier.height(40.dp))
            }
        }
    }
}

@Composable
fun QuoteInputBox(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    isCurrency: Boolean = false,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(72.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFFF0EAE6))
            .padding(horizontal = 20.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (isCurrency) {
                Text("₹ ", fontSize = 20.sp, fontWeight = FontWeight.Medium, color = Color.Gray)
            }
            androidx.compose.foundation.text.BasicTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier.fillMaxWidth(),
                textStyle = androidx.compose.ui.text.TextStyle(
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black
                ),
                keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
                decorationBox = { innerTextField ->
                    if (value.isEmpty()) {
                        Text(placeholder, color = Color.Gray, fontSize = 20.sp)
                    }
                    innerTextField()
                }
            )
        }
    }
}

@Composable
fun SummaryRow(label: String, amount: Double, locale: Locale) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.Gray, letterSpacing = 0.5.sp)
        Text("₹${String.format(locale, "%,.1f", amount)}", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.Black)
    }
}
