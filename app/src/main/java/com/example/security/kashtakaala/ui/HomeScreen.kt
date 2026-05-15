package com.example.security.kashtakaala.ui

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import com.example.security.kashtakaala.model.Design
import com.example.security.kashtakaala.ui.components.*

@Composable

fun HomeScreen(navController: NavController) {

    // Sample data for the featured section
    val designs = remember {
        mutableStateListOf(
            Design(
                id = 1,
                title = "Modern Wardrobe",
                type = "Bedroom",
                description = "Elegant wooden wardrobe with sliding doors.",
                imageUrl = "https://images.unsplash.com/photo-1595428774223-ef52624120d2?q=80&w=500",
                isFavorite = false
            ),
            Design(
                id = 2,
                title = "Classic Sofa",
                type = "Living Room",
                description = "Handcrafted teak wood sofa set.",
                imageUrl = "https://images.unsplash.com/photo-1555041469-a586c61ea9bc?q=80&w=500",
                isFavorite = true
            ),
            Design(
                id = 3,
                title = "Dining Table",
                type = "Kitchen",
                description = "Solid oak table for 6 people.",
                imageUrl = "https://images.unsplash.com/photo-1577146333359-b9f453018ed4?q=80&w=500",
                isFavorite = false
            )
        )
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = innerPadding.calculateBottomPadding())
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding() // Ensures content doesn't overlap with the system navigation bar
        ) {
            // HeaderSection handles statusBarsPadding internally to prevent overlapping with clock/icons
            HeaderSection()

            Spacer(modifier = Modifier.height(8.dp))

            // Professional Grid Menu for main features
            MenuGrid(navController)

            // Horizontal scrolling featured designs
            FeaturedSection(designs)

            // Pro-tip card for user engagement
            TipCard()

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}
