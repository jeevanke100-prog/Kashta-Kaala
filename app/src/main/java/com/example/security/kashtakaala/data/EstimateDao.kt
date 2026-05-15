package com.example.security.kashtakaala.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.security.kashtakaala.data.models.MaterialEstimate
import kotlinx.coroutines.flow.Flow

@Dao
interface EstimateDao {
    @Insert
    suspend fun insertEstimate(estimate: MaterialEstimate): Long

    @Query("SELECT * FROM material_estimates ORDER BY timestamp DESC")
    fun getAllEstimates(): Flow<List<MaterialEstimate>>

    @Query("SELECT * FROM material_estimates ORDER BY timestamp DESC LIMIT 1")
    suspend fun getLatestEstimate(): MaterialEstimate?
}
