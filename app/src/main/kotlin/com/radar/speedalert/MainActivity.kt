package com.radar.speedalert

import android.Manifest
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.content.ContextCompat
import com.radar.speedalert.ui.navigation.RadarNavGraph
import com.radar.speedalert.ui.theme.RadarTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val requestLocationPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            // Permission granted, start tracking if needed
        } else {
            // Permission denied, show user message or disable tracking
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Request foreground location permission on app start
        requestForegroundLocationPermission()

        setContent {
            RadarTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    RadarNavGraph()
                }
            }
        }
    }

    /**
     * Request foreground location permission using Activity Result API
     * This is required for GPS speed tracking
     */
    private fun requestForegroundLocationPermission() {
        val permission = Manifest.permission.ACCESS_FINE_LOCATION

        when {
            ContextCompat.checkSelfPermission(
                this,
                permission
            ) == android.content.pm.PackageManager.PERMISSION_GRANTED -> {
                // Permission already granted
            }
            shouldShowRequestPermissionRationale(permission) -> {
                // Show rationale to user explaining why permission is needed
                // For now, just request it directly
                requestLocationPermissionLauncher.launch(permission)
            }
            else -> {
                // Request permission
                requestLocationPermissionLauncher.launch(permission)
            }
        }
    }

    /**
     * Request background location permission (for Sprint 2 - foreground service implementation)
     * Only call this after user explicitly enables continuous background tracking
     */
    fun requestBackgroundLocationPermission() {
        val permission = Manifest.permission.ACCESS_BACKGROUND_LOCATION

        when {
            ContextCompat.checkSelfPermission(
                this,
                permission
            ) == android.content.pm.PackageManager.PERMISSION_GRANTED -> {
                // Permission already granted
            }
            shouldShowRequestPermissionRationale(permission) -> {
                // Show rationale to user
                requestLocationPermissionLauncher.launch(permission)
            }
            else -> {
                // Request permission
                requestLocationPermissionLauncher.launch(permission)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainActivityPreview() {
    RadarTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            // Preview placeholder
        }
    }
}
