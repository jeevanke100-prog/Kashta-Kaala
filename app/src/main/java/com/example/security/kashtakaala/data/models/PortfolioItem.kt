package com.example.security.kashtakaala.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "portfolio_items")
data class PortfolioItem(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val description: String,
    val photoUri: String,
    val timestamp: Long = System.currentTimeMillis()
)
