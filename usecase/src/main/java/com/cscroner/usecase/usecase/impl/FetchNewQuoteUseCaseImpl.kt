package com.cscroner.usecase.usecase.impl

import com.cscroner.entity.repository.QuoteRepository
import com.cscroner.usecase.usecase.FetchNewQuoteUseCase
import javax.inject.Inject

class FetchNewQuoteUseCaseImpl @Inject constructor(
    private val repository: QuoteRepository
) : FetchNewQuoteUseCase{
    override suspend fun invoke() {
        repository.fetchAndSaveQuote()
    }
}