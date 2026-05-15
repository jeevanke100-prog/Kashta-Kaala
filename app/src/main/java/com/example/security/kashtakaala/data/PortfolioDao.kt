package com.example.security.kashtakaala.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.security.kashtakaala.data.models.PortfolioItem
import kotlinx.coroutines.flow.Flow

@Dao
interface PortfolioDao {
    @Insert
    suspend fun insertItem(item: PortfolioItem): Long

    @Query("SELECT * FROM portfolio_items ORDER BY timestamp DESC")
    fun getAllItems(): Flow<List<PortfolioItem>>
}
