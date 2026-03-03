# Cashi - Cross-Platform Payment App (KMP)

## Overview
Cashi is a cross-platform payment application built using **Kotlin Multiplatform (KMP)**. The app allows users to send payments by entering a recipient's email, amount, and currency, and maintains a real-time transaction history.

This project was developed as a technical assessment to demonstrate expertise in KMP, shared business logic, clean architecture, and automated testing (BDD, Unit, and API Performance).

## Key Features
- **Send Payment**: Form-based payment initiation with validation (Email, Amount > 0, Supported Currencies: USD, EUR).
- **Transaction History**: Real-time list of past transactions fetched from **Firebase Firestore**.
- **Shared Logic**: 90% of business logic (validation, models, API client, data mapping) is shared between platforms in the `:shared` module.
- **Backend Integration**: Integration with a REST API for payment processing and Firestore for data persistence.

## Technical Stack
- **Framework**: Kotlin Multiplatform (KMP)
- **UI**: Jetpack Compose (Android)
- **Networking**: Ktor Client (Shared)
- **Database/Backend**: Firebase Firestore (via GitLive SDK for KMP)
- **Dependency Injection**: Koin
- **Serialization**: Kotlinx Serialization
- **Concurrency**: Kotlin Coroutines & Flow

## 🔗 Backend API

The backend is implemented using:

- **Java**
- **Spring Boot**
- RESTful API

Repository:

👉 https://github.com/D-Soft-Tech/CashiTakeHomeAssessment-Backend

## Architecture
The project follows **Clean Architecture** principles:
- **`:shared` Module**:
    - `domain`: Use cases, repository interfaces, and entities.
    - `data`: Repository implementations, DTOs, API services, and Mappers.
    - `utils`: Shared validation logic and helper classes.
- **`:composeApp` Module**:
    - Android-specific UI implementation using Jetpack Compose.
    - ViewModels and UI state management.

---

## Testing
The project includes a comprehensive testing suite as per the assessment requirements.

### 1. Behavior-Driven Development (BDD)
Cucumber scenarios are defined in `shared/src/commonTest/resources/features/payment.feature` to verify core business flows:
- Successful payment with valid details.
- Failure handling for invalid amounts.
- Failure handling for invalid email formats.

### 2. Unit Tests
Located in `shared/src/commonTest/kotlin/.../utils/`:
- `AppUtilsTest.kt`: Validates email formats and amount constraints.
- `TransactionParsingTest.kt`: Ensures the Ktor/Kotlinx Serialization correctly parses backend API responses.
- `EntityMapperTest.kt`: Verifies correct mapping between Data Transfer Objects (DTOs) and Domain Models.

### 3. API Performance Testing (JMeter)
A JMeter test plan is provided to test the `/payments` endpoint.
- **Focus**: Response time, throughput, and error rate under load.
- **Setup**: Configured to send POST requests with JSON payloads to the backend API.

### 4. UI Testing (Appium)
Appium scripts are configured to automate the "Send Payment" flow and verify that the "Transaction History" updates correctly on the Android emulator.

---

## Setup & Running

### Prerequisites
- Android Studio Ladybug or later.
- JDK 17+.
- A Firebase project (add `google-services.json` to the `composeApp` directory).

### How to Run
1. **Clone the repository**.
2. **Backend**: Ensure your mock server or backend API is running at the URL specified in `ApiEndpoints.kt`.
3. **Android**: Run the `:composeApp` configuration in Android Studio.
4. **Running Tests**:
    - **Unit/BDD Tests**: Run `./gradlew :shared:allTests`.
    - **JMeter**: Open the `.jmx` file in Apache JMeter and execute.
    - **Appium**: Ensure the Appium server is running and execute the Python/Java test scripts.

## Cross-Platform Potential
While this assessment focuses on the Android implementation, the architecture is designed for seamless expansion. The `:shared` module contains all the "brains" of the app. Adding an iOS UI (SwiftUI) or Desktop UI (Compose HTML/Desktop) would only require building the UI layer, as the networking, validation, and database logic are already fully implemented and tested.
