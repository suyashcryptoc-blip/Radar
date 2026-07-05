package com.radar.speedalert.di

import android.content.Context
import com.radar.speedalert.data.local.RadarDatabase
import com.radar.speedalert.data.local.SpeedDao
import com.radar.speedalert.gps.LocationTracker
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Singleton
    @Provides
    fun provideRadarDatabase(
        @ApplicationContext context: Context
    ): RadarDatabase {
        return RadarDatabase.getDatabase(context)
    }

    @Singleton
    @Provides
    fun provideSpeedDao(database: RadarDatabase): SpeedDao {
        return database.speedDao()
    }

    @Singleton
    @Provides
    fun provideLocationTracker(
        @ApplicationContext context: Context
    ): LocationTracker {
        return LocationTracker(context)
    }
}
