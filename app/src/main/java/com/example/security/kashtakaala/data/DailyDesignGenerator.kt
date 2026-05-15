package com.example.security.kashtakaala.data

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import kotlin.random.Random

/**
 * Daily design generator that gets 10 furniture images from Unsplash every day.
 * Uses date-based seeding to ensure consistent daily generation.
 */
object DailyDesignGenerator {
    
    // Curated Unsplash Photo IDs for each category to ensure high quality and similarity
    private val unsplashIds = mapOf(
        "sofa" to listOf(
            "1555041469-a586c61ea9bc", "1493663284031-b7e3aefcae8e", "1540574163026-643ea20ade25",
            "1567016432779-094069958ea5", "1586023492125-27b2c045efd7", "1611967164521-abae8fba4671",
            "1550258977-0e9294f547ea", "1513694203232-719a28e5b78e", "1567538096630-e0c55bd6374c",
            "1592078615290-033ee584e267", "1600210492490-6a9c2cd6a8a9", "1583847268964-b9dc93ee4f59"
        ),
        "bed" to listOf(
            "1505691938895-1758d7eaa511", "1522771739844-6a9f6d5f14af", "1540518614846-7ede433c70c2",
            "1566665797739-1674de7a421a", "1598928506311-c55ded91a20c", "1631679706909-1844bbd07221",
            "1505693314120-0d1fcd2216eb", "1540496954067-9a1b9b0e9b8e", "1595526904095-b7d0b78d3e8c",
            "1617806118233-8e7d9756f9e8", "1522771739844-6a9f6d5f14af", "1560448134-9a7b7b0e9b8e"
        ),
        "table" to listOf(
            "1533090161767-e6ffed986c88", "1577146333359-b9f453018ed4", "1595428774223-ef52624120d2",
            "1530018607912-eff2df114f21", "1544457070-4cd773b4d71e", "1618221195710-dd6b41faeaa6",
            "1578681920-5482c3636b9e", "1595428774223-ef52624120d2", "1617806118233-8e7d9756f9e8",
            "1567538096630-e0c55bd6374c", "1583847268964-b9dc93ee4f59", "1595526904095-b7d0b78d3e8c"
        ),
        "chair" to listOf(
            "1503602642458-232111445657", "1567538096630-e0c55bd6374c", "1581539250439-c96689b516dd",
            "1592078615290-033ee584e267", "1611486212335-0274711511ee", "1519947486511-46104454874e",
            "1592078615290-033ee584e267", "1583847268964-b9dc93ee4f59", "1567538096630-e0c55bd6374c",
            "1513694203232-719a28e5b78e", "1550258977-0e9294f547ea", "1595526904095-b7d0b78d3e8c"
        ),
        "cabinet" to listOf(
            "1551133990-79942d992e42", "1595515106969-1ce29566ff1c", "1615873968403-89e068629d51",
            "1534349762230-e09ca4865e2c", "1600585152220-90363fe7e115", "1618219908412-a29a1bb7b8ee",
            "1595515106969-1ce29566ff1c", "1583847268964-b9dc93ee4f59", "1567538096630-e0c55bd6374c",
            "1513694203232-719a28e5b78e", "1550258977-0e9294f547ea", "1595526904095-b7d0b78d3e8c"
        ),
        "shelf" to listOf(
            "1594620302200-9a7622d4a156", "1550581190-9c1c48d21d6c", "1598300042247-d088f5431f31",
            "1596753100650-681534005b73", "1616486341353-c5833ad85a2e", "1601362840469-51e4d8d59285",
            "1594620302200-9a7622d4a156", "1583847268964-b9dc93ee4f59", "1567538096630-e0c55bd6374c",
            "1513694203232-719a28e5b78e", "1550258977-0e9294f547ea", "1595526904095-b7d0b78d3e8c"
        )
    )

    private val categories = unsplashIds.keys.toList()
    
    private val styles = listOf("Modern", "Minimalist", "Scandinavian", "Industrial", "Luxury", "Contemporary")
    private val materials = listOf("Teak Wood", "Oak", "Walnut", "Metal", "Velvet", "Leather")

    /**
     * Generate exactly 10 furniture designs for the day using Unsplash images
     */
    suspend fun generateDailyDesigns(context: Context): List<FurnitureDesign> = withContext(Dispatchers.IO) {
        val today = LocalDate.now()
        val dateString = today.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"))
        val random = Random(dateString.hashCode().toLong()) // Seed for consistency
        
        val designs = mutableListOf<FurnitureDesign>()
        val usedImageIds = mutableSetOf<String>() // Track used primary image IDs
        
        // Shuffle categories for better distribution
        val shuffledCategories = categories.shuffled(random)
        
        // We want exactly 10 unique designs
        while (designs.size < 10) {
            // Cycle through categories to ensure variety
            val category = shuffledCategories[designs.size % shuffledCategories.size]
            val ids = unsplashIds[category] ?: emptyList()
            
            if (ids.isEmpty()) continue
            
            // Pick a primary ID that hasn't been used yet
            val availableIds = ids.filter { !usedImageIds.contains(it) }
            val primaryId = if (availableIds.isNotEmpty()) {
                availableIds[random.nextInt(availableIds.size)]
            } else {
                // If all IDs in this category are used, pick any from another category
                val allAvailableIds = unsplashIds.values.flatten().filter { !usedImageIds.contains(it) }
                if (allAvailableIds.isNotEmpty()) {
                    allAvailableIds[random.nextInt(allAvailableIds.size)]
                } else {
                    // Fallback: pick any ID (shouldn't happen with 72 total images)
                    ids[random.nextInt(ids.size)]
                }
            }
            
            usedImageIds.add(primaryId)
            
            // Pick a different fallback ID from the same category
            var fallbackId = ids[random.nextInt(ids.size)]
            if (fallbackId == primaryId && ids.size > 1) {
                fallbackId = ids[(ids.indexOf(primaryId) + 1) % ids.size]
            }
            
            val style = styles[random.nextInt(styles.size)]
            val material = materials[random.nextInt(materials.size)]
            val title = "$style $material ${category.replaceFirstChar { it.uppercase() }}"
            
            val primaryUrl = "https://images.unsplash.com/photo-$primaryId?auto=format&fit=crop&w=800&q=80"
            val fallbackUrl = "https://images.unsplash.com/photo-$fallbackId?auto=format&fit=crop&w=800&q=80"
            
            designs.add(
                FurnitureDesign(
                    id = "daily-$dateString-${designs.size}",
                    title = title,
                    imageUrl = primaryUrl,
                    fallbackUrl = fallbackUrl, // Store fallback for similar image replacement
                    tags = listOf(category, style.lowercase(), material.lowercase(), "modern"),
                    isModernAi = false,
                    isFavorite = false
                )
            )
        }
        
        return@withContext designs
    }

    fun getTodayDateString(): String {
        return LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"))
    }
}

/**
 * FurnitureDesign data class with fallback support
 */
data class FurnitureDesign(
    val id: String,
    val title: String,
    val imageUrl: String,
    val fallbackUrl: String? = null,
    val tags: List<String>,
    val isModernAi: Boolean = false,
    var isFavorite: Boolean = false
)
