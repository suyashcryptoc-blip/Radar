# Radar - Speed Alert Application

A modern Android application that displays real-time GPS speed with an animated speedometer interface.

## Features

- **Live GPS Speed Tracking**: Real-time speed display in km/h
- **Animated Speedometer**: Modern circular speedometer with color-coded zones
  - Green (0-60 km/h): Safe speed
  - Yellow (60-120 km/h): Moderate speed
  - Red (120-180 km/h): High speed
- **Start/Stop Tracking**: Simple button to control tracking
- **Speed Statistics**:
  - Maximum speed during session
  - Average speed
  - Speed history
- **Settings Screen**: Configure app preferences
- **Dark Mode Support**: Automatic dark theme based on system settings
- **Location Permission Handling**: Proper permission management for GPS
- **Room Database Integration**: Store speed data for analysis

## Technology Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Design System**: Material 3
- **Architecture**: MVVM with Dependency Injection (Hilt)
- **Database**: Room Database
- **Location Services**: Google Play Services Location
- **Build System**: Gradle with Kotlin DSL

## Project Structure

```
app/src/main/
├── kotlin/com/radar/speedalert/
│   ├── ui/
│   │   ├── screens/
│   │   │   ├── HomeScreen.kt
│   │   │   └── SettingsScreen.kt
│   │   ├── components/
│   │   │   └── Speedometer.kt
│   │   └── theme/
│   │       ├── Theme.kt
│   │       ├── Color.kt
│   │       └── Type.kt
│   ├── gps/
│   │   ├── LocationTracker.kt
│   │   └── PermissionHelper.kt
│   ├── viewmodel/
│   │   └── SpeedViewModel.kt
│   ├── data/
│   │   ├── local/
│   │   │   ├── SpeedEntry.kt
│   │   │   ├── SpeedDao.kt
│   │   │   └── RadarDatabase.kt
│   │   └── repository/
│   │       └── SpeedRepository.kt
│   ├── di/
│   │   └── AppModule.kt
│   ├── MainActivity.kt
│   └── RadarApplication.kt
└── res/
    ├── values/
    │   ├── strings.xml
    │   ├── colors.xml
    │   └── themes.xml
    ├── values-night/
    │   └── themes.xml
    └── xml/
        ├── data_extraction_rules.xml
        └── backup_rules.xml
```

## Getting Started

### Prerequisites

- Android Studio Flamingo or later
- Android SDK API 34 (target)
- Minimum SDK API 24
- Java 17 or later

### Installation

1. Clone the repository
2. Open the project in Android Studio
3. Wait for Gradle sync to complete
4. Build and run the app on an emulator or physical device

### Permissions

The app requires the following permissions:
- `ACCESS_FINE_LOCATION`: Precise location (GPS)
- `ACCESS_COARSE_LOCATION`: Approximate location
- `ACCESS_BACKGROUND_LOCATION`: Background location (optional, for future features)

## Architecture

The app follows MVVM architecture with the following layers:

- **UI Layer**: Compose-based screens and components
- **ViewModel Layer**: Manages UI state and business logic
- **Repository Layer**: Abstracts data sources
- **Data Layer**: Local database and API interactions
- **GPS Layer**: Location tracking and permission handling

## Future Enhancements

- Distance calculation
- Route tracking and replay
- Speed alerts and notifications
- Export trip data
- Map visualization
- Cloud synchronization

## License

MIT License
