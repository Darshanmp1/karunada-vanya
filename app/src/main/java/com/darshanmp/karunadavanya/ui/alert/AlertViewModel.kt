package com.darshanmp.karunadavanya.ui.alert

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.darshanmp.karunadavanya.data.local.PreferenceManager
import com.darshanmp.karunadavanya.data.model.Alert
import com.darshanmp.karunadavanya.data.repository.AlertRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AlertViewModel @Inject constructor(
    private val repository: AlertRepository,
    private val preferenceManager: PreferenceManager
) : ViewModel() {

    private val _animalFilter = MutableStateFlow("ALL")
    val animalFilter: StateFlow<String> = _animalFilter

    private val _talukFilter = MutableStateFlow("")
    val talukFilter: StateFlow<String> = _talukFilter

    // User's saved taluk from settings
    val userTaluk: StateFlow<String> = preferenceManager.userTaluk
        .stateIn(viewModelScope, SharingStarted.Eagerly, "")

    // Current user UID from preferences
    val currentUserUid: StateFlow<String> = preferenceManager.userUid
        .stateIn(viewModelScope, SharingStarted.Eagerly, "")

    // Warning if user's alerts have 5+ total flags
    val userFlagWarning: StateFlow<Boolean> = preferenceManager.userUid
        .flatMapLatest { uid ->
            if (uid.isNotEmpty()) {
                repository.getUserTotalFlags(uid).map { totalFlags -> totalFlags >= 5 }
            } else {
                flowOf(false)
            }
        }
        .stateIn(viewModelScope, SharingStarted.Lazily, false)

    val alerts: StateFlow<List<Alert>> = combine(
        repository.getActiveAlerts(),
        _animalFilter,
        _talukFilter
    ) { alerts, animalFilter, talukFilter ->
        alerts.filter { alert ->
            val sixHoursAgo = System.currentTimeMillis() - (6 * 60 * 60 * 1000)
            val isRecent = alert.timestamp > sixHoursAgo && alert.isActive
            val notFlagged = alert.flagCount < 3

            val matchesAnimal = animalFilter == "ALL" ||
                alert.animalType.equals(animalFilter, ignoreCase = true)

            val matchesTaluk = talukFilter.isEmpty() ||
                alert.locationTaluk.equals(talukFilter, ignoreCase = true)

            isRecent && notFlagged && matchesAnimal && matchesTaluk
        }.sortedByDescending { it.timestamp }
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun setAnimalFilter(type: String) {
        _animalFilter.value = type
    }

    fun setTalukFilter(taluk: String) {
        _talukFilter.value = taluk
    }

    fun clearFilters() {
        _animalFilter.value = "ALL"
        _talukFilter.value = ""
    }

    // Keep backward compat
    fun setFilter(animalType: String) {
        if (animalType == "All" || animalType == "ALL") {
            _animalFilter.value = "ALL"
        } else {
            _animalFilter.value = animalType
        }
    }

    fun postAlert(alert: Alert) {
        viewModelScope.launch {
            repository.postAlert(alert)
        }
    }

    fun flagAlert(alertId: String, flaggedByUid: String = "") {
        viewModelScope.launch {
            repository.flagAlert(alertId, flaggedByUid)
        }
    }
}
