package com.darshanmp.karunadavanya.data.local.dao

import androidx.room.*
import com.darshanmp.karunadavanya.data.local.entity.SpeciesEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SpeciesDao {
    @Query("SELECT * FROM species")
    fun getAllSpecies(): Flow<List<SpeciesEntity>>

    @Query("SELECT * FROM species WHERE id = :id")
    suspend fun getSpeciesById(id: Int): SpeciesEntity?

    @Query("SELECT * FROM species WHERE category = :category")
    fun getSpeciesByCategory(category: String): Flow<List<SpeciesEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(species: List<SpeciesEntity>)

    @Query("""
        SELECT species.* FROM species 
        JOIN species_fts ON species.rowid = species_fts.rowid 
        WHERE species_fts MATCH :query
    """)
    fun searchSpecies(query: String): Flow<List<SpeciesEntity>>
    
    @Query("SELECT * FROM species ORDER BY RANDOM() LIMIT 1")
    suspend fun getRandomSpecies(): SpeciesEntity?

    @Query("SELECT COUNT(*) FROM species")
    suspend fun getSpeciesCount(): Int
}
