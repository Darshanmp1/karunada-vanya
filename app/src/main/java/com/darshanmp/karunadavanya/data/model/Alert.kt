package com.darshanmp.karunadavanya.data.model

import com.google.firebase.database.IgnoreExtraProperties
import java.util.*

@IgnoreExtraProperties
data class Alert(
    val alertId: String = UUID.randomUUID().toString(),
    val animalType: String = "",
    val animalTypeKn: String = "",
    val locationVillage: String = "",
    val locationTaluk: String = "",
    val description: String = "",
    val latitude: Double? = null,
    val longitude: Double? = null,
    val timestamp: Long = System.currentTimeMillis(),
    val deviceId: String = "",
    val isActive: Boolean = true,
    var flagCount: Int = 0,
    val dangerLevel: Int = 1,
    val posterUid: String = "",
    val posterName: String = "",
    val flaggedByUids: List<String> = emptyList()
)

enum class AnimalType(val en: String, val kn: String) {
    ELEPHANT("Elephant", "ಆನೆ"),
    LEOPARD("Leopard", "ಚಿರತೆ"),
    TIGER("Tiger", "ಹುಲಿ"),
    WILD_BOAR("Wild Boar", "ಕಾಡುಹಂದಿ"),
    SNAKE("Snake", "ಹಾವು"),
    BEAR("Bear", "ಕರಡಿ"),
    OTHER("Other", "ಇತರೆ");

    companion object {
        fun fromString(value: String): AnimalType {
            return values().find { it.name == value } ?: OTHER
        }
    }
}
