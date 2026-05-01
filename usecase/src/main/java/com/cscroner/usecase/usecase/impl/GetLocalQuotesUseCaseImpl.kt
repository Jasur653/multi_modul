package com.cscroner.usecase.usecase.impl

import com.cscroner.core.model.Quote
import com.cscroner.entity.repository.QuoteRepository
import com.cscroner.usecase.usecase.GetLocalQuotesUseCase
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

internal class GetLocalQuotesUseCaseImpl @Inject constructor(
    private val repository: QuoteRepository

): GetLocalQuotesUseCase {
    override fun invoke(): Flow<List<Quote>> {
        return repository.getQuotes()
    }
}