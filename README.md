# Grama-Khata

Digital Micro-Finance Ledger App for rural shopkeepers and vendors.

## Features

- Customer management (add, edit, delete, photo, search)
- Credit/debit ledger with automatic balance calculation
- Due dashboard with today's summary
- SMS and WhatsApp payment reminders
- Daily transaction reports with share
- Offline Room Database
- Dark/light/system theme

## Tech Stack

- Kotlin
- Jetpack Compose + Material 3
- Room Database
- MVVM + Repository pattern
- Hilt
- DataStore
- Coil

## Setup

1. Open `GramaKhata` in Android Studio (Ladybug or newer recommended).
2. Let Gradle sync and download dependencies.
3. Run on an emulator or physical device (API 26+).

Debug builds include sample seed customers and transactions.

## Optional Firebase Setup

Firebase backup is optional and disabled by default.

1. Create a Firebase project.
2. Add `google-services.json` to `app/`.
3. Apply the Google Services plugin in Gradle.
4. Enable backup in Settings.

## Screens

- Dashboard (home)
- Customers
- Customer Detail
- Add/Edit Customer
- Add Transaction
- Reports
- Settings

## Balance Rules

- **Credit Given** = customer owes more
- **Payment Received** = customer owes less
- Balance = total CREDIT − total DEBIT

## Package

`com.gramakhata.app`
