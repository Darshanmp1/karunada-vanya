package com.darshanmp.karunadavanya.data.model

data class Species(
    val id: Int,
    val commonNameEn: String,
    val commonNameKn: String,
    val scientificName: String,
    val description: String,
    val funFact: String,
    val conservationStatus: String,
    val category: String,
    val imageResId: Int,
    val soundFile: String,
    val dangerLevel: Int
)
