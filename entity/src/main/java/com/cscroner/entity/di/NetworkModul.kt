package com.cscroner.entity.di

import android.content.Context
import androidx.room.Room
import com.cscroner.entity.local.AppDatabase
import com.cscroner.entity.local.QuoteDao
import com.cscroner.entity.remote.QuoteApiService
import com.cscroner.entity.repository.QuoteRepository
import com.cscroner.entity.repository.impl.QuoteRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class NetworkModule {
    @Provides
    @Singleton
    fun provideRetrofite(): Retrofit = Retrofit.Builder()
        .baseUrl("https://dummyjson.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    @Provides
    fun provideApiServise(retrofit: Retrofit): QuoteApiService=
        retrofit.create(QuoteApiService::class.java)
}

@Module
@InstallIn(SingletonComponent::class)
object DataBaseModule{
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase=
        Room.databaseBuilder(context, AppDatabase::class.java,"quotes_db").build()
    @Provides
    fun provideQuoteDao(db: AppDatabase): QuoteDao=db.quoteDao()
}

@Module
@InstallIn(SingletonComponent::class)
internal abstract class RepositoryModule(){
    @Binds
    @Singleton
    abstract fun bindQuoteRepository(impl: QuoteRepositoryImpl): QuoteRepository

}