package com.darshanmp.karunadavanya.data.remote

import com.darshanmp.karunadavanya.data.model.Alert
import com.google.firebase.database.ChildEventListener
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FirebaseAlertDataSource @Inject constructor(
    private val database: FirebaseDatabase
) {
    private val alertsRef = database.getReference("alerts")

    fun getActiveAlerts(): Flow<List<Alert>> = callbackFlow {
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val alerts = snapshot.children.mapNotNull { it.getValue(Alert::class.java) }
                    .filter { it.isActive && it.flagCount < 3 }
                    .sortedByDescending { it.timestamp }
                trySend(alerts)
            }

            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }
        alertsRef.addValueEventListener(listener)
        awaitClose { alertsRef.removeEventListener(listener) }
    }

    fun getNewAlertsFlow(): Flow<Alert> = callbackFlow {
        val listener = object : ChildEventListener {
            override fun onChildAdded(snapshot: DataSnapshot, previousChildName: String?) {
                val alert = snapshot.getValue(Alert::class.java)
                if (alert != null && alert.isActive) {
                    trySend(alert)
                }
            }
            override fun onChildChanged(snapshot: DataSnapshot, previousChildName: String?) {}
            override fun onChildRemoved(snapshot: DataSnapshot) {}
            override fun onChildMoved(snapshot: DataSnapshot, previousChildName: String?) {}
            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }
        
        // Use a query to only get alerts added AFTER the current time
        // This prevents notifying for historical alerts on app start
        val query = alertsRef.orderByChild("timestamp").startAt(System.currentTimeMillis().toDouble())
        query.addChildEventListener(listener)
        awaitClose { query.removeEventListener(listener) }
    }

    suspend fun postAlert(alert: Alert) {
        alertsRef.child(alert.alertId).setValue(alert).await()
    }

    suspend fun flagAlert(alertId: String, flaggedByUid: String = "") {
        val alertRef = alertsRef.child(alertId)
        val snapshot = alertRef.child("flagCount").get().await()
        val currentCount = snapshot.getValue(Int::class.java) ?: 0
        alertRef.child("flagCount").setValue(currentCount + 1).await()

        // Track who flagged this alert
        if (flaggedByUid.isNotEmpty()) {
            val flagsSnapshot = alertRef.child("flaggedByUids").get().await()
            val currentFlags = flagsSnapshot.children.mapNotNull { it.getValue(String::class.java) }.toMutableList()
            if (!currentFlags.contains(flaggedByUid)) {
                currentFlags.add(flaggedByUid)
                alertRef.child("flaggedByUids").setValue(currentFlags).await()
            }
        }
    }

    /**
     * Count total flags across all alerts posted by a specific user.
     * Used to determine if user should see a warning (5+ total flags).
     */
    fun getUserTotalFlags(uid: String): Flow<Int> = callbackFlow {
        val query = alertsRef.orderByChild("posterUid").equalTo(uid)
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                var totalFlags = 0
                snapshot.children.forEach { child ->
                    val flagCount = child.child("flagCount").getValue(Int::class.java) ?: 0
                    totalFlags += flagCount
                }
                trySend(totalFlags)
            }

            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }
        query.addValueEventListener(listener)
        awaitClose { query.removeEventListener(listener) }
    }

    suspend fun cleanupExpiredAlerts(expiryMillis: Long) {
        val snapshot = alertsRef.get().await()
        val now = System.currentTimeMillis()
        snapshot.children.forEach { child ->
            val timestamp = child.child("timestamp").getValue(Long::class.java) ?: 0
            if (now - timestamp > expiryMillis) {
                child.ref.child("isActive").setValue(false)
            }
        }
    }
}
