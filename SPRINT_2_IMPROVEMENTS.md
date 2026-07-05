# Sprint 2: Recommended Improvements

This document outlines the improvements recommended before Sprint 2, with implementation details and checklists.

## 1. ✅ Location Permissions (COMPLETED)

### Status: DONE
**Change**: Removed `ACCESS_BACKGROUND_LOCATION` from AndroidManifest.xml

**Rationale**: 
- Requesting background location permission at install time negatively impacts Play Store approval
- Only request it when user explicitly enables background tracking feature
- Improves user trust and app compliance

**What was changed**:
- ✅ Removed from manifest (commented out)
- ✅ Updated `PermissionHelper` with separate methods:
  - `getMinimumRequiredPermissions()` - What's needed to start app
  - `getBackgroundLocationPermission()` - Only request when needed
  - `hasBackgroundLocationPermission()` - Check if already granted

**For Sprint 2**:
- [ ] Add toggle in SettingsScreen for "Background Tracking"
- [ ] Call `MainActivity.requestBackgroundLocationPermission()` only when user enables it
- [ ] Show rationale dialog explaining why background location is needed

---

## 2. 🚧 Foreground Service (PARTIALLY IMPLEMENTED)

### Status: Scaffolding Complete, Implementation Pending
**Files created**:
- `TrackingService.kt` - Skeleton with TODO comments
- `NotificationHelper.kt` - Channel creation and notification builders

**Why needed**:
- Allows continuous speed tracking even when phone is locked/app in background
- Requires persistent notification (Android 12+ requirement)
- Uses foreground service for reliable location updates

**Current implementation**:
- ✅ Permission declarations in manifest (FOREGROUND_SERVICE, FOREGROUND_SERVICE_LOCATION)
- ✅ TrackingService class created with lifecycle methods
- ✅ NotificationHelper with channel setup
- ❌ Service not yet connected to LocationTracker
- ❌ Notification not yet built/started

**For Sprint 2 - Complete Implementation**:
```kotlin
// In TrackingService.onStartCommand():
1. Create notification with NotificationHelper.getTrackingNotificationBuilder()
2. Call startForeground(NOTIFICATION_ID, notification)
3. Inject LocationTracker
4. Launch coroutine: locationTracker.getLocationUpdates().collect { ... }
5. Save speeds to database via SpeedRepository

// In MainActivity.onCreate():
1. Call NotificationHelper.createNotificationChannels(this)

// In SettingsScreen:
1. Add toggle for "Background Tracking"
2. On toggle enabled:
   - Request background location permission
   - Start service: startService(Intent(this, TrackingService::class.java))
3. On toggle disabled:
   - Stop service: stopService(Intent(this, TrackingService::class.java))
```

---

## 3. ✅ Navigation Compose (COMPLETED)

### Status: DONE
**Files created**:
- `ui/navigation/NavGraph.kt` - Central navigation management

**What was implemented**:
- ✅ `RadarNavGraph` composable function
- ✅ Routes defined in `NavigationRoutes` object:
  - HOME
  - SETTINGS
  - HISTORY (placeholder for future)
- ✅ HomeScreen and SettingsScreen properly integrated
- ✅ Updated MainActivity to use NavGraph instead of direct screen calls

**Benefits**:
- Single source of truth for navigation
- Easy to add new screens (History, Trip Details, etc.)
- Proper back stack management
- Type-safe navigation

**For Sprint 2**:
- [ ] Add HistoryScreen composable and route
- [ ] Add TripDetailsScreen composable and route
- [ ] Implement proper navigation parameters for trip selection
- [ ] Add deep linking support

---

## 4. ✅ Build Configuration (COMPLETED)

### Status: DONE
**Changes in app/build.gradle.kts**:
```kotlin
release {
    isMinifyEnabled = true
    isShrinkResources = true
    proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
}
debug {
    isMinifyEnabled = false
    isShrinkResources = false
}
```

**Benefits**:
- **Code Minification**: Reduces APK size, obfuscates code
- **Resource Shrinking**: Removes unused resources
- **ProGuard Rules**: Applied for proper obfuscation
- **Debug variant** keeps build fast during development

**ProGuard Configuration**:
- ✅ Already includes rules for Hilt, Room, and Compose
- ✅ Preserves line numbers for debugging

**For Sprint 2**:
- [ ] Test release build for bugs/crashes
- [ ] Verify size reduction (aim for <10MB)
- [ ] Profile with ProGuard mapping file

---

## 5. ✅ Permissions via Activity Result API (COMPLETED)

### Status: DONE
**Changes in MainActivity**:
```kotlin
private val requestLocationPermissionLauncher = registerForActivityResult(
    ActivityResultContracts.RequestPermission()
) { isGranted: Boolean ->
    // Handle permission result
}

private fun requestForegroundLocationPermission() {
    // Uses Activity Result API instead of deprecated requestPermissions()
}
```

**What was improved**:
- ✅ Replaced custom permission handling with Activity Result API
- ✅ Added `requestLocationPermissionLauncher` for clean permission flow
- ✅ Separate method for background location (only when needed)
- ✅ Proper rationale handling

**Benefits**:
- Modern API (non-deprecated)
- Cleaner callback handling
- Better separation of concerns
- Easier to test

**For Sprint 2**:
- [ ] Add permission result handling for UI feedback
- [ ] Show dialogs when permission is denied
- [ ] Add retry mechanism

---

## Summary of Changes

| Feature | Status | Priority | Sprint |
|---------|--------|----------|--------|
| Location permissions split | ✅ Complete | High | 1 |
| Foreground service scaffold | 🚧 Partial | High | 2 |
| Navigation Compose | ✅ Complete | High | 1 |
| Build optimizations | ✅ Complete | Medium | 1 |
| Activity Result API | ✅ Complete | High | 1 |

---

## Testing Checklist for Sprint 2

- [ ] Test release build size
- [ ] Test background tracking with locked screen
- [ ] Verify persistent notification appears
- [ ] Test permission flows (granted, denied, rationale)
- [ ] Verify no crashes with ProGuard enabled
- [ ] Test navigation between all screens
- [ ] Test Settings toggles
- [ ] Profile battery usage with background service

---

## Next Steps

1. **Immediate** (Before next session):
   - Build and test the app with these changes
   - Verify no build errors with Gradle 8.2.0

2. **Sprint 2 Kickoff**:
   - Complete TrackingService implementation
   - Add SettingsScreen background tracking toggle
   - Create History screen
   - Add trip data visualization

3. **Post-Sprint 2**:
   - Implement deep linking
   - Add widget for quick access
   - Implement cloud backup
