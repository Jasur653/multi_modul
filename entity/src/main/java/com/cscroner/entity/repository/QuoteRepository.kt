package com.cscroner.entity.repository

import com.cscroner.core.model.Quote
import kotlinx.coroutines.flow.Flow

interface QuoteRepository {

    fun getQuotes(): Flow<List<Quote>>


    suspend fun fetchAndSaveQuote()
}