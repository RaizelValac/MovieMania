package com.example.moviemania.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.moviemania.repo.MovieRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@HiltWorker
class SyncWorker@AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val repository: MovieRepository): CoroutineWorker(context, params)
 {
     override suspend fun doWork(): Result {
         return withContext(Dispatchers.IO) {
             try {
                 repository.refreshMovies()
                 Result.success()
             }
             catch (e: Exception) {
                 e.printStackTrace()
                 Result.retry()
             }

         }

     }
}