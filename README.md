# Campus Taxi (Keimyung University Mobile App Project)

Passenger taxi booking Android app built with Kotlin, Material 3, Room, MapLibre, and Firebase Realtime Database.

## Features
- **Authentication:** Email/password registration, sign-in, and password reset via Firebase Auth.
- **Manual Campus Selection:** Pick between Keimyung University Seongseo campus and Keimyung University Station without requiring GPS permissions.
- **Route & Fare Estimation:** Interactive MapLibre map with distance-based fare calculation (`Standard` and `Large` tiers).
- **Idempotent Booking:** Uses local Room persistence (`Pending`) and UUID checks before submitting to Firebase Realtime Database to prevent duplicate rides on retry.
- **Trip History & Settings:** Offline receipt history with Room and accessibility text-scaling via Jetpack DataStore.

## How to Run
1. Open the `CampusTaxi` project in **Android Studio**.
2. Copy `firebase.properties.example` to `firebase.properties` in the project root.
3. Add your Firebase project credentials (`API_KEY`, `APP_ID`, `PROJECT_ID`, `DATABASE_URL`) into `firebase.properties`.
4. Copy `database.rules.json` into your Firebase Realtime Database Rules tab and publish.
5. Sync Gradle and run on an Android emulator or physical device (API 26+).

## Running Tests
```bash
./gradlew testDebugUnitTest
```
