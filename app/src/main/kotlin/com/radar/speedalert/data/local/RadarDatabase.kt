package com.radar.speedalert.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [SpeedEntry::class],
    version = 1,
    exportSchema = false
)
abstract class RadarDatabase : RoomDatabase() {
    abstract fun speedDao(): SpeedDao

    companion object {
        @Volatile
        private var INSTANCE: RadarDatabase? = null

        fun getDatabase(context: Context): RadarDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    RadarDatabase::class.java,
                    "radar_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
