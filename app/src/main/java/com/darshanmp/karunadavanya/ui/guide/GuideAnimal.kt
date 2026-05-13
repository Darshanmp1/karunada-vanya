package com.darshanmp.karunadavanya.ui.guide

data class GuideAnimal(
    val id: String,
    val nameEn: String,
    val nameKn: String,
    val emoji: String,
    val dangerLevel: Int,        // 1=safe 2=caution 3=dangerous
    val whatToDo: List<String>,
    val whatNotToDo: List<String>,
    val didYouKnow: String,
    val animalType: String       // matches AnimalType enum name
)
