# Wellness Tracker App 🏋️

A full-featured Android application for tracking daily fitness, nutrition, and hydration activities with secure multi-user support, database persistence, and advanced filtering capabilities.

This app is designed with clean architecture principles, secure authentication practices, and a user-focused interface to provide a seamless personal wellness tracking experience.

---

## ✨ Features

### 🔐 Secure Authentication
- User registration with input validation
- Passwords securely hashed before storage
- Duplicate username prevention
- Login verification using hashed password comparison
- Proper session management with logout protection
- Back navigation disabled after authentication to prevent session bypass

---

### 🏠 Personalized Home Dashboard
- Dynamic welcome message (retrieved from database)
- Profile image support
- Central navigation hub to all features
- Clean, intuitive layout

---

### 🏋️ Daily Workout Log
- Multi-line scrollable notes
- Multiple workout type selection:
  - Cardio
  - Strength Training
  - Yoga
  - Sports
  - Stretching
- Automatic system date storage
- Persistent storage in SQLite

---

### 🥗 Nutrition Log
- Multi-line meal input
- Categorization:
  - Breakfast
  - Lunch
  - Dinner
  - Snacks
- Date-based tracking
- Stored per user

---

### 💧 Hydration Tracker
- Numeric input (0–20 cups)
- Automatic date association
- Per-user storage and retrieval

---

### 📊 View My Entries
Comprehensive user dashboard that displays:

- Workout entries
- Nutrition entries
- Hydration records
- Entry category labeling
- Date tracking
- Record deletion support

Each user sees only their own records through proper relational filtering.

---

### 🔎 Advanced Filtering & Search (Bonus Implemented)
- Filter by category:
  - Workout
  - Nutrition
  - Hydration
- Keyword-based search (case-insensitive)
  - Example: searching “run” returns all entries containing “run”
- Dynamic UI updates based on filter selection

---

### 💡 Workout Tips Module (Bonus Implemented)
- Dedicated Workout Tips page
- Category-based dropdown:
  - Strength
  - Flexibility
  - Cardio
- Tips dynamically retrieved from a dedicated database table
- Helper method used to populate database on first launch

---

### 🌐 Helpful Resources
External fitness and wellness links that open in the system browser.

---

## 🗄️ Database Architecture

- SQLite database integration
- Proper data types for each field
- User-based relational structure
- System date automatically stored for all entries
- Password hashing before storage
- Multi-user session separation

The app fully supports multiple independent user sessions:
- Each user maintains isolated logs
- Data is filtered by user ID
- Secure logout restores authentication state

---

## 🧩 Architecture & Design

- Modular activity structure
- Fragment integration for improved UI modularity
- Clean navigation flow
- Defensive input validation
- Realistic end-user design decisions

---

## 🛠️ Tech Stack

- Java
- Android SDK
- Android Studio
- SQLite
- XML Layouts
- Fragments

---

## 🔐 Security Considerations

- Password hashing before storage
- Input validation for all fields
- Alphanumeric username enforcement
- Secure session transitions
- Back stack management to prevent unauthorized navigation

---

## 📦 Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/muditjha20/Wellness-Tracker-App.git
   ```

2. Open in Android Studio.

3. Build and run on an emulator or Android device.

---

## 🚀 Future Improvements

- Cloud sync support
- Analytics dashboard
- Graphical hydration/workout visualization
- Dark mode
- Enhanced profile customization

---

## 📄 License

This project is licensed under the MIT License — see the [LICENSE](LICENSE) file for details.
