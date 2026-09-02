# Instant Mechanic Service App 🚗🛠️

A native Android application built using Jetpack Compose and Kotlin that allows users to explore local auto mechanics, inspect garage services/details, and book vehicle service requests.

---

## 🏗️ Architecture Explanation

This project follows **Modern Android Architecture Guidelines** using a single-activity, state-driven UI setup.

* **UI Layer (Jetpack Compose):** Built purely with declarative Compose UI screens (`HomeDirectoryScreen`, `DetailDirectoryScreen`, `ServiceDirectoryScreen`). State changes trigger UI recomposition naturally.
* **State Management (ViewModel & StateFlow):** Unidirectional Data Flow (UDF) managed via `ViewModel` and `StateFlow` (`HomeViewModel`, `DetailViewModel`, `ServiceViewModel`). UI elements observe state flows and emit user events back to ViewModels.
* **Navigation:** Custom state-driven UI routing using Kotlin `sealed class Screen` state inside `MainActivity` (avoiding fragment transaction overhead and heavy third-party routing dependencies).
* **Data Layer (Repository Pattern):** `UserRepository` abstracts data operations. It interfaces with an asynchronous mock network service layer (`MockApiService`) simulating REST API responses and latency using Kotlin Coroutines.

---

## 📡 API & Data Details

The app uses an isolated asynchronous data model layer (`UserDto.kt`) that simulates network interactions:

* **`getMechanics()`:** Fetches all nearby garages with details (rating, location, open/closed status, available services).
* **`getMechanicById(id)`:** Queries detailed profile data for a specific mechanic.
* **`submitRequest(mechanicId, formState)`:** Posts customer vehicle booking details and returns a simulated confirmation request ID (`REQ-XXXX`).

---

## ⚙️ Setup & Installation Instructions

### Prerequisites
* **Android Studio:** Jellyfish / Ladybug or newer
* **JDK Version:** Java 17+
* **Kotlin Version:** 2.0+
* **Min SDK:** 24 (Android 7.0) | **Target SDK:** 34

### Building & Running the App
1. Clone this repository:
   ```bash
   git clone [https://github.com/YOUR_GITHUB_USERNAME/MechanicServiceApp.git](https://github.com/YOUR_GITHUB_USERNAME/MechanicServiceApp.git)