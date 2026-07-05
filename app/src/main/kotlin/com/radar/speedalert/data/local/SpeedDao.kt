package com.radar.speedalert.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SpeedDao {
    @Insert
    suspend fun insertSpeed(speedEntry: SpeedEntry)

    @Query("SELECT * FROM speed_entries WHERE sessionId = :sessionId ORDER BY timestamp DESC")
    fun getSpeedsBySession(sessionId: String): Flow<List<SpeedEntry>>

    @Query("SELECT MAX(speed) FROM speed_entries WHERE sessionId = :sessionId")
    fun getMaxSpeed(sessionId: String): Flow<Float?>

    @Query("SELECT AVG(speed) FROM speed_entries WHERE sessionId = :sessionId")
    fun getAverageSpeed(sessionId: String): Flow<Float?>

    @Query("DELETE FROM speed_entries WHERE sessionId = :sessionId")
    suspend fun deleteSpeedsBySession(sessionId: String)

    @Query("DELETE FROM speed_entries")
    suspend fun deleteAllSpeeds()
}
