package com.darshanmp.karunadavanya.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.darshanmp.karunadavanya.data.repository.AlertRepository
import com.darshanmp.karunadavanya.util.Constants
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import timber.log.Timber

@HiltWorker
class AlertCleanupWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val repository: AlertRepository
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        return try {
            Timber.d("Running AlertCleanupWorker")
            val expiryMillis = Constants.ALERT_EXPIRY_HOURS * 60 * 60 * 1000
            repository.cleanupExpiredAlerts(expiryMillis)
            Result.success()
        } catch (e: Exception) {
            Timber.e(e, "Error in AlertCleanupWorker")
            Result.retry()
        }
    }
}
