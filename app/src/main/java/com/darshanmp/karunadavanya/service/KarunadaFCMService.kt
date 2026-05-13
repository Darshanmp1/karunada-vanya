package com.darshanmp.karunadavanya.service

import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import com.darshanmp.karunadavanya.R
import com.darshanmp.karunadavanya.ui.MainActivity
import com.darshanmp.karunadavanya.util.NotificationHelper
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import dagger.hilt.android.AndroidEntryPoint
import timber.log.Timber
import javax.inject.Inject

@AndroidEntryPoint
class KarunadaFCMService : FirebaseMessagingService() {

    @Inject
    lateinit var notificationHelper: NotificationHelper

    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)
        Timber.tag("KarunadaFCM").d("Message received from: ${message.from}")
        message.notification?.let {
            Timber.tag("KarunadaFCM").d("Notification Title: ${it.title}, Body: ${it.body}")
        }
        Timber.tag("KarunadaFCM").d("Data payload: ${message.data}")

        val title = message.data["title"] ?: message.notification?.title ?: "Wildlife Alert"
        val body = message.data["body"] ?: message.notification?.body ?: "New sighting in your area"

        notificationHelper.showNotification(title, body)
    }


    override fun onNewToken(token: String) {
        super.onNewToken(token)
        Timber.tag("KarunadaFCM").d("Refreshed FCM Token: $token")
    }
}
