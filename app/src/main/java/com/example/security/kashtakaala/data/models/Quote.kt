package com.example.security.kashtakaala.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quotes")
data class Quote(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val designName: String,
    val woodType: String,
    val woodSquareFeet: Double,
    val materialCost: Double,
    val laborCost: Double,
    val otherCosts: Double,
    val gstPercentage: Double,
    val totalCost: Double,
    val timestamp: Long = System.currentTimeMillis()
)
