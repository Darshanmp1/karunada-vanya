package com.darshanmp.karunadavanya.data.local.dao

import androidx.room.*
import com.darshanmp.karunadavanya.data.local.entity.GeminiCacheEntity

@Dao
interface GeminiCacheDao {
    @Query("SELECT * FROM gemini_cache WHERE speciesId = :speciesId AND language = :language LIMIT 1")
    suspend fun getCachedResponse(speciesId: Int, language: String): GeminiCacheEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCache(cache: GeminiCacheEntity)

    @Query("DELETE FROM gemini_cache WHERE cachedAt < :timestamp")
    suspend fun deleteOldCache(timestamp: Long)
}
