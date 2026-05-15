package com.example.security.kashtakaala.model

data class Design(
    val id: Int,
    val title: String,
    val type: String,
    val description: String,
    val imageUrl: String,
    var isFavorite: Boolean = false
)