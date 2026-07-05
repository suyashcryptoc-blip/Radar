package com.radar.speedalert.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "speed_entries")
data class SpeedEntry(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val speed: Float,
    val timestamp: Long,
    val latitude: Double,
    val longitude: Double,
    val sessionId: String
)
