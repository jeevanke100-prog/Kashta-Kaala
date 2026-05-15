package com.example.security.kashtakaala.data

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

/**
 * Persistent storage for daily generated designs
 * Uses SharedPreferences to cache designs and track generation dates
 */
class DesignStorage(context: Context) {
    
    private val sharedPreferences: SharedPreferences = 
        context.getSharedPreferences("daily_designs", Context.MODE_PRIVATE)
    private val gson = Gson()
    
    companion object {
        private const val KEY_DESIGNS = "daily_designs"
        private const val KEY_LAST_GENERATED_DATE = "last_generated_date"
        private const val KEY_DESIGN_COUNT = "design_count"
        private const val KEY_CACHE_VERSION = "cache_version"
        private const val CURRENT_CACHE_VERSION = 2 // Increment to force cache clear
    }
    
    /**
     * Save daily designs to persistent storage
     */
    fun saveDailyDesigns(designs: List<FurnitureDesign>) {
        val designsJson = gson.toJson(designs)
        sharedPreferences.edit()
            .putString(KEY_DESIGNS, designsJson)
            .putString(KEY_LAST_GENERATED_DATE, DailyDesignGenerator.getTodayDateString())
            .putInt(KEY_DESIGN_COUNT, designs.size)
            .putInt(KEY_CACHE_VERSION, CURRENT_CACHE_VERSION)
            .apply()
    }
    
    /**
     * Load daily designs from persistent storage
     */
    fun loadDailyDesigns(): List<FurnitureDesign> {
        val designsJson = sharedPreferences.getString(KEY_DESIGNS, null)
        return if (designsJson != null) {
            val type = object : TypeToken<List<FurnitureDesign>>() {}.type
            gson.fromJson(designsJson, type) ?: emptyList()
        } else {
            emptyList()
        }
    }
    
    /**
     * Get the last generation date
     */
    fun getLastGeneratedDate(): String? {
        return sharedPreferences.getString(KEY_LAST_GENERATED_DATE, null)
    }
    
    /**
     * Get the number of cached designs
     */
    fun getCachedDesignCount(): Int {
        return sharedPreferences.getInt(KEY_DESIGN_COUNT, 0)
    }
    
    /**
     * Check if we have cached designs for today
     */
    fun hasTodayDesigns(): Boolean {
        val lastDate = getLastGeneratedDate()
        val today = DailyDesignGenerator.getTodayDateString()
        val cacheVersion = sharedPreferences.getInt(KEY_CACHE_VERSION, 0)
        return lastDate == today && getCachedDesignCount() > 0 && cacheVersion == CURRENT_CACHE_VERSION
    }
    
    /**
     * Clear all cached designs (for testing or reset)
     */
    fun clearCache() {
        sharedPreferences.edit()
            .remove(KEY_DESIGNS)
            .remove(KEY_LAST_GENERATED_DATE)
            .remove(KEY_DESIGN_COUNT)
            .remove(KEY_CACHE_VERSION)
            .apply()
    }
}
