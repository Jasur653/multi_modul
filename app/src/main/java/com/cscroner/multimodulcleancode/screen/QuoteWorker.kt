package com.cscroner.multimodulcleancode.screen

import android.content.Context
import android.util.Log
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.cscroner.entity.local.QuoteDao
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.flow.first

@HiltWorker
class QuoteWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted workerParams: WorkerParameters,
    private val quoteDao: QuoteDao,
    private val notificationHelper: NotificationHelper
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        Log.d("TTT", "Work ishga tushdi!")
        return try {
            val quotes = quoteDao.getAllQuotes().first()
            if (quotes.isNotEmpty()) {
                val lastQuote = quotes.last()
                notificationHelper.showQuoteNotification(lastQuote.text)
            }
            Result.success()
        } catch (e: Exception) {
            Result.failure()
        }
    }
}