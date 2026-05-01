package com.cscroner.entity.remote

import com.cscroner.entity.local.QuoteDto
import retrofit2.http.GET

interface QuoteApiService {
    @GET("quotes/random")
    suspend fun getRandomQuote(): QuoteDto
}