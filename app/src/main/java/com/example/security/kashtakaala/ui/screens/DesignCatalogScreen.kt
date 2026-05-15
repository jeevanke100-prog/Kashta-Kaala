package com.example.security.kashtakaala.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.security.kashtakaala.data.AppDatabase
import com.example.security.kashtakaala.data.DesignStorage
import com.example.security.kashtakaala.data.DailyDesignGenerator
import com.example.security.kashtakaala.data.FurnitureDesign
import com.example.security.kashtakaala.data.models.FavoriteDesign
import com.example.security.kashtakaala.navigation.Routes
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DesignCatalogScreen(navController: NavController) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All") }
    
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    
    // Daily design generation system with persistent storage
    var designs by remember { mutableStateOf<List<FurnitureDesign>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    
    val designStorage = remember { DesignStorage(context) }
    
    // Generate or load daily designs
    LaunchedEffect(Unit) {
        coroutineScope.launch {
            isLoading = true
            
            // Check if we have today's designs cached
            if (designStorage.hasTodayDesigns()) {
                // Load cached designs
                val cachedDesigns = designStorage.loadDailyDesigns()
                designs = cachedDesigns
                isLoading = false
            } else {
                // Generate new designs for today using Unsplash
                val newDesigns = DailyDesignGenerator.generateDailyDesigns(context)
                designs = newDesigns
                designStorage.saveDailyDesigns(newDesigns)
                isLoading = false
            }
        }
    }
    
    val categories = listOf("All", "Sofa", "Bed", "Table", "Chair", "Cabinet", "Shelf")

    // Filter Logic
    val filteredDesigns = designs.filter { design ->
        val matchesCategory = selectedCategory == "All" || design.tags.contains(selectedCategory.lowercase())
        val matchesSearch = design.title.contains(searchQuery, ignoreCase = true) ||
                design.tags.any { it.contains(searchQuery, ignoreCase = true) }
        matchesCategory && matchesSearch
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Column {
                        Text("Design Catalog", color = Color.White)
                        if (!isLoading && designs.isNotEmpty()) {
                            Text(
                                "Daily Unsplash Curated (${designs.size} designs)",
                                style = MaterialTheme.typography.bodySmall.copy(color = Color.Cyan),
                                modifier = Modifier.alpha(0.8f)
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                actions = {
                    if (!isLoading) {
                        IconButton(
                            onClick = {
                                coroutineScope.launch {
                                    isLoading = true
                                    val newDesigns = DailyDesignGenerator.generateDailyDesigns(context)
                                    designs = newDesigns
                                    designStorage.saveDailyDesigns(newDesigns)
                                    isLoading = false
                                }
                            },
                        ) {
                            Icon(
                                modifier = Modifier.combinedClickable(
                                    onClick = {
                                        coroutineScope.launch {
                                            isLoading = true
                                            val newDesigns = DailyDesignGenerator.generateDailyDesigns(context)
                                            designs = newDesigns
                                            designStorage.saveDailyDesigns(newDesigns)
                                            isLoading = false
                                        }
                                    },
                                    onLongClick = {
                                        coroutineScope.launch {
                                            isLoading = true
                                            designStorage.clearCache()
                                            val newDesigns = DailyDesignGenerator.generateDailyDesigns(context)
                                            designs = newDesigns
                                            designStorage.saveDailyDesigns(newDesigns)
                                            isLoading = false
                                        }
                                    }
                                ),
                                imageVector = Icons.Default.Refresh,
                                contentDescription = "Refresh Designs",
                                tint = Color.White
                            )
                        }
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
        ) {
            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                placeholder = { Text("Smart search (e.g., 'bedroom' or 'leather')") },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFF1E1E1E),
                    unfocusedContainerColor = Color(0xFF1E1E1E),
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                ),
                shape = RoundedCornerShape(12.dp)
            )

            // Horizontal Filter Chips
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(categories) { category ->
                    FilterChip(
                        selected = selectedCategory == category,
                        onClick = { selectedCategory = category },
                        label = { Text(category) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = Color.White,
                            labelColor = Color.LightGray
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            borderColor = if (selectedCategory == category) Color.Transparent else Color.DarkGray,
                            enabled = true,
                            selected = selectedCategory == category
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            if (isLoading) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        CircularProgressIndicator(
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(48.dp)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            "Fetching Daily Designs...",
                            style = MaterialTheme.typography.bodyMedium.copy(color = Color.LightGray)
                        )
                    }
                }
            } else if (filteredDesigns.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            Icons.Default.Search,
                            contentDescription = null,
                            modifier = Modifier.size(64.dp),
                            tint = Color.Gray
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            "No designs found",
                            style = MaterialTheme.typography.bodyLarge.copy(color = Color.Gray)
                        )
                    }
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    contentPadding = PaddingValues(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(filteredDesigns) { design ->
                        DesignCard(
                            design = design,
                            onClick = {
                                navController.navigate(Routes.createEstimatorRoute(design.id))
                            },
                            onToggleFavorite = {
                                val newList = designs.map {
                                    if (it.id == design.id) it.copy(isFavorite = !it.isFavorite) else it
                                }
                                designs = newList
                                
                                coroutineScope.launch {
                                    val db = AppDatabase.getDatabase(context)
                                    if (!design.isFavorite) {
                                        db.favoriteDao().insertFavorite(
                                            FavoriteDesign(
                                                designId = design.id,
                                                title = design.title,
                                                imageUrl = design.imageUrl
                                            )
                                        )
                                        Toast.makeText(context, "Added to Favorites!", Toast.LENGTH_SHORT).show()
                                    } else {
                                        db.favoriteDao().removeFavorite(design.id)
                                        Toast.makeText(context, "Removed from Favorites!", Toast.LENGTH_SHORT).show()
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DesignCard(design: FurnitureDesign, onClick: () -> Unit, onToggleFavorite: () -> Unit) {
    var currentImageUrl by remember { mutableStateOf(design.imageUrl) }
    
    Card(
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
            .clickable { onClick() }
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            AsyncImage(
                model = currentImageUrl,
                contentDescription = design.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
                onError = {
                    // If image fails to load, replace with fallback similar image
                    if (design.fallbackUrl != null && currentImageUrl != design.fallbackUrl) {
                        currentImageUrl = design.fallbackUrl!!
                    }
                }
            )
            
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Brush.verticalGradient(
                        colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.8f)),
                        startY = 150f
                    ))
            )
            
            IconButton(
                onClick = { onToggleFavorite() },
                modifier = Modifier.align(Alignment.TopEnd)
            ) {
                Icon(
                    if (design.isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                    contentDescription = "Favorite",
                    tint = if (design.isFavorite) Color.Red else Color.White
                )
            }

            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(12.dp)
            ) {
                Text(
                    text = design.title,
                    style = MaterialTheme.typography.bodyMedium.copy(color = Color.White, fontWeight = FontWeight.SemiBold)
                )
            }
        }
    }
}
