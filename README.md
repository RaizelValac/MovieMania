# 🎬 MovieMania

A professional Android application for movie discovery, featuring offline caching and background synchronization.

## 🏗️ Tech Stack
* **Language:** Kotlin
* **Architecture:** MVVM + Repository Pattern
* **Network:** Retrofit + Moshi + OkHttp Interceptor (API Key Security)
* **Local Data:** Room Database (Offline First)
* **Dependency Injection:** Dagger Hilt
* **Background Sync:** WorkManager (Daily Updates)
* **UI:** Jetpack Compose (LazyVerticalGrid, Coil)

## 🔑 Key Features
* **Secure API:** Uses `local.properties` and Gradle `BuildConfig` to secure the TMDB API Key.
* **Offline Mode:** Caches `Now Playing` movies to local storage for access without internet.
* **Smart Sync:** Background worker refreshes content every 24 hours (with retry policies).