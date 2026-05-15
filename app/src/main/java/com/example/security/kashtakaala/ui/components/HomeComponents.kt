package com.example.security.kashtakaala.ui.components


import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.unit.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.security.kashtakaala.model.Design
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder

// 🔥 HEADER (With Status Bar Padding)
@Composable
fun HeaderSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF6D4C41),
                        Color(0xFF4E342E)
                    )
                )
            )
            .statusBarsPadding()
            .padding(horizontal = 20.dp, vertical = 30.dp)
    ) {
        Column {
            Text("Kashta-Kala",
                color = Color.White,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold)

            Spacer(modifier = Modifier.height(4.dp))

            Text("Digital Design Catalog for\nProfessional Carpenters",
                color = Color.White.copy(0.85f),
                fontSize = 14.sp)
        }
    }
}

// 🔥 MENU GRID
@Composable
fun MenuGrid(navController: NavController) {
    val items = listOf(
        "Design Catalog" to "catalog",
        "Material Estimator" to "estimator",
        "Price Calculator" to "calculator",
        "My Portfolio" to "portfolio"
    )

    Column(modifier = Modifier.padding(12.dp)) {
        Row(modifier = Modifier.fillMaxWidth()) {
            MenuCard(items[0].first, Modifier.weight(1f)) { navController.navigate(items[0].second) }
            MenuCard(items[1].first, Modifier.weight(1f)) { navController.navigate(items[1].second) }
        }
        Row(modifier = Modifier.fillMaxWidth()) {
            MenuCard(items[2].first, Modifier.weight(1f)) { navController.navigate(items[2].second) }
            MenuCard(items[3].first, Modifier.weight(1f)) { navController.navigate(items[3].second) }
        }
    }
}

@Composable
fun MenuCard(title: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Card(
        modifier = modifier
            .padding(8.dp)
            .height(110.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(
                text = title,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF4E342E),
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}

@Composable
fun FeaturedSection(designs: MutableList<Design>) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("★ Featured Designs",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF4E342E))

        Spacer(modifier = Modifier.height(12.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            items(designs.size) { index ->
                DesignCard(designs[index]) {
                    designs[index] = designs[index].copy(
                        isFavorite = !designs[index].isFavorite
                    )
                }
            }
        }
    }
}

@Composable
fun DesignCard(design: Design, onFavClick: () -> Unit) {
    Card(
        modifier = Modifier.width(240.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column {
            Box {
                AsyncImage(
                    model = design.imageUrl,
                    contentDescription = null,
                    modifier = Modifier
                        .height(150.dp)
                        .fillMaxWidth(),
                    contentScale = androidx.compose.ui.layout.ContentScale.Crop
                )

                IconButton(
                    onClick = onFavClick,
                    modifier = Modifier.align(Alignment.TopEnd)
                ) {
                    Icon(
                        imageVector = if (design.isFavorite)
                            Icons.Default.Star else Icons.Default.StarBorder,
                        contentDescription = null,
                        tint = if (design.isFavorite) Color.Yellow else Color.White
                    )
                }
            }

            Column(modifier = Modifier.padding(12.dp)) {
                Text(design.type, color = Color.Gray, fontSize = 11.sp)
                Text(design.title, fontWeight = FontWeight.Bold, maxLines = 1)
                Text(design.description, fontSize = 12.sp, maxLines = 2, color = Color.DarkGray)
            }
        }
    }
}

@Composable
fun TipCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF8D6E63)),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text("Pro Carpenter Tip",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp)
            
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                "Measure twice, cut once! Always add 10% extra wood to your estimate for safety.",
                color = Color.White.copy(0.9f)
            )
        }
    }
}
