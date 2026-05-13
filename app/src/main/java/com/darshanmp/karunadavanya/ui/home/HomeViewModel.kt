package com.darshanmp.karunadavanya.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.darshanmp.karunadavanya.data.repository.GeminiRepository
import com.darshanmp.karunadavanya.data.repository.SpeciesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val speciesRepository: SpeciesRepository,
    private val geminiRepository: GeminiRepository,
    private val preferenceManager: com.darshanmp.karunadavanya.data.local.PreferenceManager
) : ViewModel() {

    private val _dailyInsight = MutableStateFlow<String>("")
    val dailyInsight: StateFlow<String> = _dailyInsight

    private val _isCached = MutableStateFlow(false)
    val isCached: StateFlow<Boolean> = _isCached

    init {
        viewModelScope.launch {
            speciesRepository.checkAndSeedDatabase()
            refreshInsight()
        }
    }

    fun refreshInsight() {
        viewModelScope.launch {
            val today = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(java.util.Date())
            
            // Check cache first
            val cachedDate = preferenceManager.dailyInsightDate.first()
            if (cachedDate == today) {
                val cachedText = preferenceManager.dailyInsight.first()
                if (!cachedText.isNullOrEmpty()) {
                    _dailyInsight.value = cachedText
                    _isCached.value = false
                    return@launch
                }
            }

            val species = speciesRepository.getRandomSpecies()
            if (species != null) {
                val prompt = "Give one surprising fact about Karnataka\'s ${species.commonNameEn} " +
                        "that most people don\'t know. Make it exciting and under 40 words. Respond in English."
                
                val result = geminiRepository.generateContent(prompt)
                result.onSuccess { insight ->
                    _dailyInsight.value = insight
                    _isCached.value = false
                    preferenceManager.saveDailyInsight(insight, today)
                }.onFailure {
                    // Fallback to offline species fact
                    _dailyInsight.value = preferenceManager.dailyInsight.first() ?: species.funFact
                    _isCached.value = true
                }
            }
        }
    }
}
