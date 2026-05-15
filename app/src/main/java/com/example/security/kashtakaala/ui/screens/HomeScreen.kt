package com.example.security.kashtakaala.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.security.kashtakaala.navigation.Routes
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.delay

val kashtaGradient = Brush.verticalGradient(
    colors = listOf(Color(0xFF1E1E1E), Color(0xFF2B2B2B))
)

val cardGradient = Brush.horizontalGradient(
    colors = listOf(Color(0xFF333333), Color(0xFF4A4A4A))
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    var tipIndex by remember { mutableStateOf(0) }
    var showMenu by remember { mutableStateOf(false) }
    val tips = listOf(
        "Tip: Always measure twice, cut once.",
        "Tip: Sanding with the grain ensures a smooth finish.",
        "Tip: Use wood filler sparingly for a natural look.",
        "Tip: Keep your chisels sharp for cleaner joinery.",
        "Tip: Let glue cure fully before applying strain."
    )
    
    val context = LocalContext.current
    val auth = FirebaseAuth.getInstance()

    LaunchedEffect(Unit) {
        while (true) {
            delay(5000)
            tipIndex = (tipIndex + 1) % tips.size
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        "Kashta-Kala", 
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    ) 
                },
                actions = {
                    IconButton(onClick = { showMenu = !showMenu }) {
                        Icon(
                            imageVector = Icons.Default.AccountCircle,
                            contentDescription = "User Menu",
                            tint = Color.White
                        )
                    }
                    DropdownMenu(
                        expanded = showMenu,
                        onDismissRequest = { showMenu = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("Logout") },
                            onClick = {
                                auth.signOut()
                                navController.navigate(Routes.LOGIN) {
                                    popUpTo(Routes.HOME) { inclusive = true }
                                }
                            },
                            leadingIcon = {
                                Icon(Icons.Default.Logout, contentDescription = null)
                            }
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1E1E1E)
                )
            )
        },
        bottomBar = {
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.fillMaxWidth(),
                tonalElevation = 8.dp
            ) {
                Text(
                    text = tips[tipIndex],
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    ),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(kashtaGradient)
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(16.dp))
                HomeScreenCard(
                    title = "Design Catalog",
                    description = "Browse high-quality modern furniture designs to show your customers.",
                    icon = Icons.Filled.Collections,
                    imageUrl = "https://images.unsplash.com/photo-1555041469-a586c61ea9bc?auto=format&fit=crop&w=800&q=80",
                    onClick = { navController.navigate(Routes.CATALOG) }
                )
            }
            item {
                HomeScreenCard(
                    title = "Material Estimator",
                    description = "Calculate exact square footage and wood needed for your next piece.",
                    icon = Icons.Filled.Calculate,
                    imageUrl = "https://images.unsplash.com/photo-1572045558988-cb9401babb3d?auto=format&fit=crop&w=800&q=80",
                    onClick = { navController.navigate(Routes.createEstimatorRoute()) }
                )
            }
            item {
                HomeScreenCard(
                    title = "Price Quotes",
                    description = "View generated bills, labor costs, and invoices. Share PDF with clients.",
                    icon = Icons.Filled.Receipt,
                    imageUrl = "https://images.unsplash.com/photo-1450101499163-c8848c66ca85?auto=format&fit=crop&w=800&q=80",
                    onClick = { navController.navigate(Routes.createQuoteRoute()) }
                )
            }
            item {
                HomeScreenCard(
                    title = "My Portfolio",
                    description = "Display your completed artisan works to build instant client trust.",
                    icon = Icons.Filled.HomeRepairService,
                    imageUrl = "https://images.unsplash.com/photo-1582282218084-5f4e64fca182?auto=format&fit=crop&w=800&q=80",
                    onClick = { navController.navigate(Routes.PORTFOLIO) }
                )
            }
            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
fun HomeScreenCard(title: String, description: String, icon: ImageVector, imageUrl: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            AsyncImage(
                model = imageUrl,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            // Dim overlay
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.5f))
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                verticalArrangement = Arrangement.Bottom
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(32.dp))
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = title,
                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold, color = Color.White)
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium.copy(color = Color.LightGray)
                )
            }
        }
    }
}
