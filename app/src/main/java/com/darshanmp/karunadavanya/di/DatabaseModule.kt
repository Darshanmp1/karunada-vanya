package com.darshanmp.karunadavanya.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.darshanmp.karunadavanya.data.local.AppDatabase
import com.darshanmp.karunadavanya.data.local.dao.GeminiCacheDao
import com.darshanmp.karunadavanya.data.local.dao.SpeciesDao
import com.darshanmp.karunadavanya.data.local.entity.SpeciesEntity
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "karunada_vanya.db"
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    fun provideSpeciesDao(database: AppDatabase): SpeciesDao {
        return database.speciesDao()
    }

    @Provides
    fun provideGeminiCacheDao(database: AppDatabase): GeminiCacheDao {
        return database.geminiCacheDao()
    }
}
