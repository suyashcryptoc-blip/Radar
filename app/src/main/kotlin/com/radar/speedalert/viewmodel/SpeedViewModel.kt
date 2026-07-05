package com.radar.speedalert.viewmodel

import android.location.Location
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.radar.speedalert.data.local.SpeedEntry
import com.radar.speedalert.data.repository.SpeedRepository
import com.radar.speedalert.gps.LocationTracker
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class SpeedViewModel @Inject constructor(
    private val locationTracker: LocationTracker,
    private val speedRepository: SpeedRepository
) : ViewModel() {

    private val _currentSpeed = mutableStateOf(0f)
    val currentSpeed: State<Float> = _currentSpeed

    private val _isTracking = mutableStateOf(false)
    val isTracking: State<Boolean> = _isTracking

    private val _maxSpeed = mutableStateOf(0f)
    val maxSpeed: State<Float> = _maxSpeed

    private val _averageSpeed = mutableStateOf(0f)
    val averageSpeed: State<Float> = _averageSpeed

    private val _speedList = mutableStateOf<List<Float>>(emptyList())
    val speedList: State<List<Float>> = _speedList

    private var lastLocation: Location? = null
    private val sessionId = UUID.randomUUID().toString()
    private var speedCount = 0
    private var totalSpeed = 0f

    fun startTracking() {
        _isTracking.value = true
        _currentSpeed.value = 0f
        _maxSpeed.value = 0f
        _averageSpeed.value = 0f
        _speedList.value = emptyList()
        speedCount = 0
        totalSpeed = 0f

        viewModelScope.launch {
            locationTracker.getLocationUpdates().collect { location ->
                updateSpeed(location)
            }
        }
    }

    fun stopTracking() {
        _isTracking.value = false
    }

    private fun updateSpeed(location: Location) {
        if (!_isTracking.value) return

        val speed = location.speed * 3.6f // Convert m/s to km/h
        _currentSpeed.value = speed

        // Update statistics
        if (speed > _maxSpeed.value) {
            _maxSpeed.value = speed
        }

        totalSpeed += speed
        speedCount++
        _averageSpeed.value = totalSpeed / speedCount

        // Add to list
        _speedList.value = _speedList.value + speed

        // Save to database
        viewModelScope.launch {
            speedRepository.insertSpeed(
                SpeedEntry(
                    speed = speed,
                    timestamp = System.currentTimeMillis(),
                    latitude = location.latitude,
                    longitude = location.longitude,
                    sessionId = sessionId
                )
            )
        }

        lastLocation = location
    }
}
