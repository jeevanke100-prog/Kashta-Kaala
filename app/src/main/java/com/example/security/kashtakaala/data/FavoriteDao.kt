package com.example.security.kashtakaala.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.security.kashtakaala.data.models.FavoriteDesign
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(favorite: FavoriteDesign): Long

    @Query("DELETE FROM favorite_designs WHERE designId = :designId")
    suspend fun removeFavorite(designId: String): Int

    @Query("SELECT * FROM favorite_designs ORDER BY timestamp DESC")
    fun getAllFavorites(): Flow<List<FavoriteDesign>>
}
