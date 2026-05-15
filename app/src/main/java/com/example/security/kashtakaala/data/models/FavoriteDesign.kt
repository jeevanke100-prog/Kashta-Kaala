package com.example.security.kashtakaala.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_designs")
data class FavoriteDesign(
    @PrimaryKey val designId: String,
    val title: String,
    val imageUrl: String,
    val timestamp: Long = System.currentTimeMillis()
)
