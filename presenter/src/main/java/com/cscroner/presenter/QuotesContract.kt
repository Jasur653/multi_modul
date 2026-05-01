package com.cscroner.presenter

import com.cscroner.core.model.Quote

class QuotesContract {
    data class UiState(
        val isLoading: Boolean = false,
        val quotes: List<Quote> = emptyList(),
        val error: String? = null
    )

    sealed class UiIntent {
        object LoadLocalQuotes : UiIntent()
        object FetchNewQuote : UiIntent()
    }
}