package com.darshanmp.karunadavanya.data.repository

import com.darshanmp.karunadavanya.data.local.dao.SpeciesDao
import com.darshanmp.karunadavanya.data.local.entity.SpeciesEntity
import kotlinx.coroutines.flow.Flow
import timber.log.Timber
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SpeciesRepository @Inject constructor(
    private val speciesDao: SpeciesDao
) {
    fun getAllSpecies(): Flow<List<SpeciesEntity>> = speciesDao.getAllSpecies()

    fun getSpeciesByCategory(category: String): Flow<List<SpeciesEntity>> {
        return if (category == "All") speciesDao.getAllSpecies()
        else speciesDao.getSpeciesByCategory(category)
    }

    fun searchSpecies(query: String): Flow<List<SpeciesEntity>> = speciesDao.searchSpecies(query)

    suspend fun getSpeciesById(id: Int): SpeciesEntity? = speciesDao.getSpeciesById(id)

    suspend fun getRandomSpecies(): SpeciesEntity? = speciesDao.getRandomSpecies()

    suspend fun checkAndSeedDatabase() {
        val seedData = SpeciesEntity.getSeedData()
        val currentCount = speciesDao.getSpeciesCount()
        
        // If we added more species to the code, sync them to the database
        if (currentCount < seedData.size) {
            speciesDao.insertAll(seedData)
            Timber.d("Seeded ${seedData.size} species to database")
        }
    }
}
