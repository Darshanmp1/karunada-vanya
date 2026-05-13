package com.darshanmp.karunadavanya.util

import com.darshanmp.karunadavanya.data.repository.AlertRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AlertNotificationManager @Inject constructor(
    private val repository: AlertRepository,
    private val notificationHelper: NotificationHelper
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    fun startListening() {
        scope.launch {
            Timber.tag("AlertManager").d("Started listening for new alerts...")
            repository.getNewAlertsFlow().collectLatest { alert ->
                // Trigger notification for every new alert added to DB
                Timber.tag("AlertManager").d("New alert detected: ${alert.animalType} at ${alert.locationVillage}")
                
                notificationHelper.showNotification(
                    "New Wildlife Sighting!",
                    "${alert.animalType} spotted in ${alert.locationVillage} (${alert.locationTaluk}). Stay alert!"
                )
            }
        }
    }
}
