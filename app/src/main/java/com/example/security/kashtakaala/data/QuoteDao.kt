package com.example.security.kashtakaala.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.security.kashtakaala.data.models.Quote
import kotlinx.coroutines.flow.Flow

@Dao
interface QuoteDao {
    @Insert
    suspend fun insertQuote(quote: Quote): Long

    @Query("SELECT * FROM quotes ORDER BY timestamp DESC")
    fun getAllQuotes(): Flow<List<Quote>>
    
    @Query("SELECT * FROM quotes WHERE id = :quoteId LIMIT 1")
    suspend fun getQuoteById(quoteId: Int): Quote?
}
