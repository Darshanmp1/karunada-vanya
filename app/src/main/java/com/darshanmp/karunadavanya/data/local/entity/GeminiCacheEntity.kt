package com.darshanmp.karunadavanya.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "gemini_cache",
    foreignKeys = [
        ForeignKey(
            entity = SpeciesEntity::class,
            parentColumns = ["id"],
            childColumns = ["speciesId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["speciesId"])] // Added index to fix warning and improve performance
)
data class GeminiCacheEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val speciesId: Int,
    val language: String,
    val response: String,
    val cachedAt: Long
)
