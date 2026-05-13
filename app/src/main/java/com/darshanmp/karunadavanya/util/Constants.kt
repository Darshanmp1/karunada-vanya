package com.darshanmp.karunadavanya.util

object Constants {
    const val GEMINI_BASE_URL = "https://generativelanguage.googleapis.com/"
    const val ALERT_EXPIRY_HOURS = 6L
    const val MAX_ALERTS_PER_HOUR = 3
    const val DEBOUNCE_SEARCH_MS = 300L
    
    val KARNATAKA_FOREST_TALUKS = listOf(
        "Bandipur", "Nagarhole", "Dandeli", "Bhadra", "BR Hills", 
        "Kudremukh", "Sharavathi", "Cauvery", "MM Hills", "Mookambika"
    ).sorted()
}
