package com.cscroner.usecase.di

import com.cscroner.usecase.usecase.FetchNewQuoteUseCase
import com.cscroner.usecase.usecase.GetLocalQuotesUseCase
import com.cscroner.usecase.usecase.impl.FetchNewQuoteUseCaseImpl
import com.cscroner.usecase.usecase.impl.GetLocalQuotesUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
internal interface UseCaseModule {
    @Binds
    fun bindGetLocalUseCase(impl: GetLocalQuotesUseCaseImpl): GetLocalQuotesUseCase
    @Binds
    fun bindFetchNewQuotesUseCase(impl: FetchNewQuoteUseCaseImpl): FetchNewQuoteUseCase
}