package com.darshanmp.karunadavanya.data.local.entity

import androidx.room.Entity
import androidx.room.Fts4

@Fts4(contentEntity = SpeciesEntity::class)
@Entity(tableName = "species_fts")
data class SpeciesFtsEntity(
    val commonNameEn: String,
    val commonNameKn: String,
    val scientificName: String,
    val category: String
)
