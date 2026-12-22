# Personal Expense Tracker

A beginner-friendly Android application built with **Java, XML, SQLite, and RecyclerView**. It helps users record daily spending and review a monthly spending summary.

## Problem statement
Many students and individuals lose track of small daily purchases. This app provides a simple offline way to record expenses, categorize them, and understand monthly spending.


## Features
- Add an expense with amount, category, and description.
- View all saved expenses in a RecyclerView.
- Long-press an expense to delete it after confirmation.
- View current-month total spending.
- View spending totals grouped by category.
- Store data locally using SQLite; no internet connection or account is required.

## Technology
- Language: Java
- UI: XML layouts + Material Components
- Local database: SQLiteOpenHelper
- Lists: AndroidX RecyclerView
- Navigation: explicit Intents between Activities
- Minimum Android version: Android 6.0 (API 23)

## Screens / Activities
1. **MainActivity** – monthly total and recent expenses.
2. **AddExpenseActivity** – input form and validation.
3. **SummaryActivity** – monthly total and category breakdown.

## Project structure
```text
PersonalExpenseTracker/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/expensetracker/
│   │   │   ├── MainActivity.java
│   │   │   ├── AddExpenseActivity.java
│   │   │   ├── SummaryActivity.java
│   │   │   ├── DatabaseHelper.java
│   │   │   ├── Expense.java
│   │   │   ├── ExpenseAdapter.java
│   │   │   └── CategoryAdapter.java
│   │   ├── res/layout/
│   │   └── AndroidManifest.xml
│   └── build.gradle
├── build.gradle
├── settings.gradle
└── README.md
```

## Run in Android Studio
1. Install Android Studio (a recent stable version) and the Android SDK Platform 35.
2. Extract or clone this repository.
3. In Android Studio, choose **Open** and select the project root folder (the folder containing `settings.gradle`).
4. Allow Gradle to sync and install the required dependencies.
5. Connect an Android device with USB debugging enabled, or create an emulator (API 23 or newer).
6. Press **Run**.

The first Gradle sync requires an internet connection to download Android Gradle Plugin and libraries.

## Build an APK
In Android Studio, select **Build → Build Bundle(s) / APK(s) → Build APK(s)**. The debug APK is normally created at:

`app/build/outputs/apk/debug/app-debug.apk`

You can also run `./gradlew assembleDebug` if you have a Gradle wrapper installed. This source package does not include a prebuilt APK.

## Test checklist
- Add a valid expense and verify it appears on the home screen.
- Try an empty amount and verify validation is shown.
- Add expenses in different categories and inspect the summary.
- Long-press an expense and confirm deletion.
- Close and reopen the app; verify saved records remain.

## Database design
Table: `expenses`

| Column | Type | Purpose |
|---|---|---|
| id | INTEGER PRIMARY KEY AUTOINCREMENT | Unique expense ID |
| amount | REAL | Expense amount |
| category | TEXT | Selected category |
| description | TEXT | Optional note |
| date | TEXT | Date stored as yyyy-MM-dd |

The monthly total and category totals are calculated using SQLite aggregate queries.

## Architecture
The project uses a simple Activity-based architecture suitable for a lab demonstration:
- Activities manage screens and user interactions.
- `DatabaseHelper` owns SQLite table creation and data queries.
- `Expense` is the data model.
- RecyclerView adapters bind database records to list rows.

## Limitations and future work
- Currency is currently displayed as PKR (Rs.).
- Records are stored only on the device; there is no cloud backup or synchronization.
- Monthly summary is based on the device's current month.
- Future versions could add edit functionality, charts, CSV export, budgets, reminders, biometric lock, and Firebase backup.

## GitHub upload
Create a new GitHub repository, extract this ZIP, then upload the project files (including `README.md` and `README.pdf`) or use Git:
```bash
git init
git add .
git commit -m "Initial Personal Expense Tracker Android project"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
git push -u origin main
```

## Academic note
This is a complete starter project for an Android development lab. Run it on an emulator/device, take genuine screenshots, test the flows, and customize the design and documentation before submitting it as your own coursework. Do not claim a live demo or APK build until you have performed them.
