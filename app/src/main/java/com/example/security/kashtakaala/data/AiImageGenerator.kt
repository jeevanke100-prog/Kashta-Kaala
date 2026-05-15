package com.example.security.kashtakaala.data

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.*
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.io.File
import java.io.FileOutputStream
import com.example.security.kashtakaala.BuildConfig

/**
 * AI Image Generator using OpenAI DALL-E API
 * Generates unique furniture images and stores them locally for offline access
 */
class AiImageGenerator(private val context: Context) {
    
    private val client = OkHttpClient()
    private val apiKey = BuildConfig.OPENAI_API_KEY
    
    companion object {
        private const val BASE_URL = "https://api.openai.com/v1/images/generations"
        private const val IMAGE_SIZE = "512x512" // Smaller size for faster generation
        private const val QUALITY = "standard"
    }
    
    /**
     * Generate AI image for furniture design
     */
    suspend fun generateFurnitureImageSimple(
        furnitureType: String,
        style: String,
        material: String,
        color: String,
        generationDate: String,
        index: Int
    ): String = withContext(Dispatchers.IO) {
        
        println("=== AI Image Generation Started ===")
        println("Furniture Type: $furnitureType")
        println("Style: $style")
        println("Material: $material")
        println("Color: $color")
        println("Generation Date: $generationDate")
        println("Index: $index")
        
        // Check if image already exists locally
        val localImagePath = getLocalImagePath(generationDate, index)
        val localFile = File(localImagePath)
        
        if (localFile.exists()) {
            println("Image already exists locally: $localImagePath")
            return@withContext localImagePath
        }
        
        try {
            // Create detailed prompt for furniture generation
            val prompt = createFurniturePrompt(furnitureType, style, material, color)
            println("Generated prompt: $prompt")
            
            // Call OpenAI API
            val imageUrl = callOpenAiApi(prompt)
            
            if (imageUrl != null) {
                println("OpenAI API Success: $imageUrl")
                // Download and save image locally
                downloadAndSaveImage(imageUrl, localImagePath)
                println("Image saved to: $localImagePath")
                return@withContext localImagePath
            } else {
                println("OpenAI API returned null URL")
            }
            
        } catch (e: Exception) {
            println("AI Image Generation Error: ${e.message}")
            e.printStackTrace()
        }
        
        // Always create a high-quality placeholder as fallback
        println("Creating high-quality placeholder as fallback")
        val placeholderGenerator = PlaceholderGenerator(context)
        val placeholderPath = placeholderGenerator.generatePlaceholder(furnitureType, style, material, color)
        return@withContext placeholderPath
    }
    
    /**
     * Create detailed furniture prompt for AI generation
     */
    private fun createFurniturePrompt(
        furnitureType: String,
        style: String,
        material: String,
        color: String
    ): String {
        return "A high-quality, professional product photograph of a $style $color $material $furnitureType, " +
                "modern minimalist design, clean background, studio lighting, " +
                "interior design catalog style, 4K resolution, " +
                "commercial furniture photography, elegant and sophisticated"
    }
    
    /**
     * Call OpenAI DALL-E API
     */
    private suspend fun callOpenAiApi(prompt: String): String? = withContext(Dispatchers.IO) {
        try {
            println("Making OpenAI API call...")
            
            val json = JSONObject().apply {
                put("model", "dall-e-3")
                put("prompt", prompt)
                put("n", 1)
                put("size", IMAGE_SIZE)
                put("quality", QUALITY)
                put("response_format", "url")
            }
            
            val body = json.toString().toRequestBody("application/json".toMediaType())
            
            val request = Request.Builder()
                .url(BASE_URL)
                .header("Authorization", "Bearer $apiKey")
                .header("Content-Type", "application/json")
                .post(body)
                .build()
            
            val response = client.newCall(request).execute()
            
            println("OpenAI Response Code: ${response.code}")
            
            if (response.isSuccessful) {
                val responseBody = response.body?.string()
                println("OpenAI Response Body: $responseBody")
                
                val responseJson = JSONObject(responseBody ?: "")
                val data = responseJson.getJSONArray("data")
                if (data.length() > 0) {
                    val firstItem = data.getJSONObject(0)
                    val imageUrl = firstItem.getString("url")
                    println("OpenAI Success: $imageUrl")
                    return@withContext imageUrl
                } else {
                    println("OpenAI Error: No data in response")
                }
            } else {
                val errorBody = response.body?.string()
                println("OpenAI Error Response: ${response.code} - ${response.message}")
                println("OpenAI Error Body: $errorBody")
            }
        } catch (e: Exception) {
            println("OpenAI API Exception: ${e.message}")
            e.printStackTrace()
        }
        
        return@withContext null
    }
    
    /**
     * Download image from URL and save locally
     */
    private suspend fun downloadAndSaveImage(imageUrl: String, localPath: String) = withContext(Dispatchers.IO) {
        try {
            val request = Request.Builder()
                .url(imageUrl)
                .build()
            
            val response = client.newCall(request).execute()
            
            if (response.isSuccessful) {
                val inputStream = response.body?.byteStream()
                val file = File(localPath)
                file.parentFile?.mkdirs()
                
                inputStream?.use { input ->
                    FileOutputStream(file).use { output ->
                        input.copyTo(output)
                    }
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    
    /**
     * Get local file path for generated image
     */
    private fun getLocalImagePath(generationDate: String, index: Int): String {
        return "${context.filesDir}/ai_images/${generationDate}_${index}.jpg"
    }
    
    /**
     * Clear old cached images (older than 7 days)
     */
    suspend fun clearOldCache() = withContext(Dispatchers.IO) {
        val aiImagesDir = File("${context.filesDir}/ai_images")
        if (aiImagesDir.exists()) {
            val cutoffTime = System.currentTimeMillis() - (7 * 24 * 60 * 60 * 1000) // 7 days ago
            
            aiImagesDir.listFiles()?.forEach { file ->
                if (file.lastModified() < cutoffTime) {
                    file.delete()
                }
            }
        }
    }
    
    /**
     * Check if AI image exists locally
     */
    fun imageExists(generationDate: String, index: Int): Boolean {
        val localPath = getLocalImagePath(generationDate, index)
        return File(localPath).exists()
    }
}
