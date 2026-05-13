package com.darshanmp.karunadavanya.data.repository

import com.darshanmp.karunadavanya.data.model.Alert
import com.darshanmp.karunadavanya.data.remote.FirebaseAlertDataSource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AlertRepository @Inject constructor(
    private val remoteDataSource: FirebaseAlertDataSource
) {
    fun getActiveAlerts(): Flow<List<Alert>> = remoteDataSource.getActiveAlerts()
    
    fun getNewAlertsFlow(): Flow<Alert> = remoteDataSource.getNewAlertsFlow()

    suspend fun postAlert(alert: Alert) = remoteDataSource.postAlert(alert)

    suspend fun flagAlert(alertId: String, flaggedByUid: String = "") =
        remoteDataSource.flagAlert(alertId, flaggedByUid)

    fun getUserTotalFlags(uid: String): Flow<Int> =
        remoteDataSource.getUserTotalFlags(uid)

    suspend fun cleanupExpiredAlerts(expiryMillis: Long) = 
        remoteDataSource.cleanupExpiredAlerts(expiryMillis)
}
