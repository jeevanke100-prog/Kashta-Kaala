package com.example.security.kashtakaala.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "material_estimates")
data class MaterialEstimate(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val designId: String?,
    val designName: String?,
    val length: Double,
    val width: Double,
    val height: Double,
    val woodType: String,
    val calculatedSqFt: Double,
    val timestamp: Long = System.currentTimeMillis()
)
