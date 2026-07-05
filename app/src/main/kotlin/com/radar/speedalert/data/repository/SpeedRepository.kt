package com.radar.speedalert.data.repository

import com.radar.speedalert.data.local.SpeedDao
import com.radar.speedalert.data.local.SpeedEntry
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SpeedRepository @Inject constructor(
    private val speedDao: SpeedDao
) {
    suspend fun insertSpeed(speedEntry: SpeedEntry) {
        speedDao.insertSpeed(speedEntry)
    }

    fun getSpeedsBySession(sessionId: String): Flow<List<SpeedEntry>> {
        return speedDao.getSpeedsBySession(sessionId)
    }

    fun getMaxSpeed(sessionId: String): Flow<Float?> {
        return speedDao.getMaxSpeed(sessionId)
    }

    fun getAverageSpeed(sessionId: String): Flow<Float?> {
        return speedDao.getAverageSpeed(sessionId)
    }

    suspend fun deleteSpeedsBySession(sessionId: String) {
        speedDao.deleteSpeedsBySession(sessionId)
    }

    suspend fun deleteAllSpeeds() {
        speedDao.deleteAllSpeeds()
    }
}
