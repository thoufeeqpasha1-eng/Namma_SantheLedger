# Namma-Santhe Ledger

A digital khata (ledger) Android app for small village market vendors to track credit (Udari) given to customers. Built to replace error-prone paper notebooks with a simple, offline-first mobile solution.

> **"Namma Santhe"** means **"Our Market"** in Kannada.

---

## Student Details

| Field | Detail |
|-------|--------|
| **Name** | THOUFEEQ PASHA |
| **USN** | 1ME22CS163 |
| **College** | MS Engineering College |
| **Academic Year** | 2025-2026 |

---

## Features

- **Instant Dashboard** — Total outstanding dues displayed immediately on launch
- **2-Step Transactions** — Add credit or payment in just two taps (select customer, enter amount)
- **Searchable Ledger** — Find any customer instantly by searching their name
- **WhatsApp Reminders** — Send payment reminders via WhatsApp with one tap
- **100% Offline** — No internet required; all data stored locally using Room Database
- **Color-Coded UI** — RED for credit (Udari), GREEN for payments received
- **Large Fonts** — 18sp+ for all amounts, designed for vendors with limited tech experience
- **Today's Summary** — Daily overview of credits given and payments received

---

## Screenshots

| Home Dashboard | Add Transaction | Customer Detail |
|:-:|:-:|:-:|
| Total outstanding, today's summary, customer list | Step 1: Select customer, Step 2: Enter amount | Balance, transaction history, WhatsApp reminder |

---

## Tech Stack

| Component | Technology |
|-----------|------------|
| Language | Kotlin |
| Architecture | MVVM (ViewModel + LiveData) |
| Database | Room DB (SQLite, offline) |
| UI | XML Layouts + Material Design 3 |
| Navigation | Jetpack Navigation Component |
| Async | Kotlin Coroutines |
| Min SDK | 24 (Android 7.0) |
| Build | Gradle 8.9 + AGP 8.7.0 |

---

## Project Structure

```
com.nammasanthe.ledger/
├── data/
│   ├── entity/          # Customer, Transaction, CustomerWithBalance
│   ├── dao/             # CustomerDao, TransactionDao
│   ├── database/        # AppDatabase (Room singleton)
│   └── repository/      # LedgerRepository
├── viewmodel/           # HomeViewModel, AddTransactionViewModel, CustomerDetailViewModel
├── ui/
│   ├── home/            # HomeFragment (Dashboard)
│   ├── addtransaction/  # AddTransactionFragment (2-step flow)
│   ├── customerdetail/  # CustomerDetailFragment + WhatsApp
│   ├── customers/       # CustomersListFragment
│   ├── todaysummary/    # TodaySummaryFragment
│   └── adapters/        # CustomerAdapter, TransactionAdapter, CustomerSelectAdapter
├── MainActivity.kt
└── LedgerApplication.kt
```

---

## Database Schema

### Customer
| Field | Type | Description |
|-------|------|-------------|
| id | Long | Primary Key (auto-generated) |
| name | String | Customer name |
| phone | String | Phone number (optional) |

### Transaction
| Field | Type | Description |
|-------|------|-------------|
| id | Long | Primary Key (auto-generated) |
| customerId | Long | Foreign Key → Customer |
| amount | Double | Amount in ₹ |
| type | String | "CREDIT" or "PAYMENT" |
| note | String | Optional note |
| timestamp | Long | Unix timestamp (ms) |

---

## How to Build & Run

### Prerequisites
- Android Studio (Hedgehog or newer)
- JDK 17 or 21
- Android device or emulator (API 24+)

### Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/YOUR_USERNAME/Namma-Santhe-Ledger.git
   ```

2. **Open in Android Studio**
   - File → Open → Select the cloned folder

3. **Sync Gradle**
   - Android Studio will auto-prompt; click "Sync Now"

4. **Run the app**
   - Connect your phone via USB (enable USB Debugging) or use an emulator
   - Click the Run button (green play icon)

### Build Release APK

```bash
./gradlew assembleRelease
```

The APK will be at: `app/build/outputs/apk/release/app-release-unsigned.apk`

To build a **signed APK** for distribution:
1. In Android Studio: Build → Generate Signed Bundle/APK
2. Select APK
3. Create a new keystore or use existing
4. Choose "release" build variant
5. The signed APK can be shared directly or uploaded to a hosting service

---

## Download & Demo

### Install the APK

1. Download the APK from the [Releases](https://github.com/YOUR_USERNAME/Namma-Santhe-Ledger/releases) section
2. Transfer to your Android phone
3. Enable "Install from Unknown Sources" in Settings
4. Open the APK to install

### Live Demo Link

> After building the signed APK, upload it to a file hosting service and replace this with your link:
>
> **[Download Namma-Santhe Ledger APK](https://your-link-here.com)**

---

## App Screens

### Screen 1 — Home Dashboard
- Large card: "Total Outstanding Dues: ₹XXXX"
- Today's summary: Credit given today | Payments today
- Search bar for finding customers
- Customer list with individual balances
- FAB button for adding transactions

### Screen 2 — Add Transaction (2-Step)
- **Step 1:** Select or create a customer
- **Step 2:** Enter amount via numeric keypad, choose Credit/Payment, add note, Save

### Screen 3 — Customer Detail
- Customer info (name, phone)
- Net balance (large, color-coded)
- Full transaction history
- WhatsApp reminder button with pre-filled message

---

## Architecture

```
┌─────────────────────────────────────────────┐
│                 VIEW LAYER                   │
│  Fragments + XML Layouts + Adapters          │
│  (observes LiveData from ViewModels)         │
├─────────────────────────────────────────────┤
│              VIEWMODEL LAYER                 │
│  HomeViewModel, AddTransactionViewModel      │
│  CustomerDetailViewModel (LiveData + State)  │
├─────────────────────────────────────────────┤
│             REPOSITORY LAYER                 │
│  LedgerRepository (single source of truth)   │
├─────────────────────────────────────────────┤
│               DATA LAYER                     │
│  Room Database + DAOs + Entity Classes       │
│  (SQLite — fully offline)                    │
└─────────────────────────────────────────────┘
```

---

## License

This project is developed as part of academic coursework at MS Engineering College.

---

## Acknowledgements

- Google's Android Developer Documentation
- Material Design 3 Guidelines
- Jetpack Architecture Components

---

*Developed by THOUFEEQ PASHA (1ME22CS163) | MS Engineering College | 2025-2026*
