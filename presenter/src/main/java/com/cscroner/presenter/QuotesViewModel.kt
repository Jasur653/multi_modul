package com.cscroner.presenter

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cscroner.usecase.usecase.FetchNewQuoteUseCase
import com.cscroner.usecase.usecase.GetLocalQuotesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class QuotesViewModel @Inject constructor(
    private val getLocalQuotesUseCase: GetLocalQuotesUseCase,
    private val fetchNewQuoteUseCase: FetchNewQuoteUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(QuotesContract.UiState())
    val uiState: StateFlow<QuotesContract.UiState> = _uiState.asStateFlow()

    init {
        handleIntent(QuotesContract.UiIntent.LoadLocalQuotes)
    }

    fun handleIntent(intent: QuotesContract.UiIntent) {
        when (intent) {
            is QuotesContract.UiIntent.LoadLocalQuotes -> loadQuotes()
            is QuotesContract.UiIntent.FetchNewQuote -> fetchQuote()
        }
    }

    private fun loadQuotes() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            getLocalQuotesUseCase().collect { list ->
                _uiState.update { it.copy(isLoading = false, quotes = list) }
            }
        }
    }

    private fun fetchQuote() {
        viewModelScope.launch {
            try {
                fetchNewQuoteUseCase()
            } catch (e: Exception) {
                _uiState.update { it.copy(error = e.message) }
            }
        }
    }
}