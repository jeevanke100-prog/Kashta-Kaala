package com.example.security.kashtakaala.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.security.kashtakaala.data.models.PortfolioItem
import com.example.security.kashtakaala.data.models.Quote
import com.example.security.kashtakaala.data.models.MaterialEstimate
import com.example.security.kashtakaala.data.models.FavoriteDesign

@Database(
    entities = [Quote::class, PortfolioItem::class, MaterialEstimate::class, FavoriteDesign::class], 
    version = 2, 
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun quoteDao(): QuoteDao
    abstract fun portfolioDao(): PortfolioDao
    abstract fun estimateDao(): EstimateDao
    abstract fun favoriteDao(): FavoriteDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "kashtakala_database"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
