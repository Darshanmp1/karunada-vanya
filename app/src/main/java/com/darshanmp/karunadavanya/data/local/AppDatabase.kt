package com.darshanmp.karunadavanya.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.darshanmp.karunadavanya.data.local.dao.GeminiCacheDao
import com.darshanmp.karunadavanya.data.local.dao.SpeciesDao
import com.darshanmp.karunadavanya.data.local.entity.GeminiCacheEntity
import com.darshanmp.karunadavanya.data.local.entity.SpeciesEntity
import com.darshanmp.karunadavanya.data.local.entity.SpeciesFtsEntity

@Database(
    entities = [SpeciesEntity::class, SpeciesFtsEntity::class, GeminiCacheEntity::class],
    version = 3,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun speciesDao(): SpeciesDao
    abstract fun geminiCacheDao(): GeminiCacheDao
}
