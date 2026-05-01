package com.cscroner.entity.repository.impl

import com.cscroner.core.model.Quote
import com.cscroner.entity.local.QuoteDao
import com.cscroner.entity.mapper.toDomain
import com.cscroner.entity.mapper.toEntity
import com.cscroner.entity.remote.QuoteApiService
import com.cscroner.entity.repository.QuoteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

internal class QuoteRepositoryImpl @Inject constructor(
    private val apiService: QuoteApiService,
    private val quoteDao: QuoteDao
) : QuoteRepository {

    override fun getQuotes(): Flow<List<Quote>> {
        return quoteDao.getAllQuotes().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun fetchAndSaveQuote() {
        val remoteQuote = apiService.getRandomQuote()
        quoteDao.insertQuote(remoteQuote.toEntity())
    }
}