package com.cscroner.usecase.usecase

import com.cscroner.core.model.Quote
import kotlinx.coroutines.flow.Flow

interface GetLocalQuotesUseCase {
    operator fun invoke(): Flow<List<Quote>>
}