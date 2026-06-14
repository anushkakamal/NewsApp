# 📰 NewsApp — Live News Android Application

A modern Android news app that fetches live headlines and allows users to search and save articles, built with Kotlin and MVVM architecture.

## Screenshots
*Coming soon — will be added after UI completion*

## Features
- 🌏 Live top headlines from Australia (NewsAPI)
- 🔍 Search any topic in real time with debounce
- 🔖 Save articles locally to read later
- 🗑️ Swipe to delete saved articles with undo
- 📄 Read full articles in built-in WebView
- 📶 Internet connectivity detection

## Tech Stack
- **Language:** Kotlin
- **Architecture:** MVVM + Repository Pattern
- **Networking:** Retrofit 2 + OkHttp (REST API)
- **Database:** Room (SQLite) — offline saved articles
- **Image Loading:** Glide
- **UI:** Material Design 3, ViewBinding
- **Navigation:** Jetpack Navigation Component
- **Async:** Kotlin Coroutines + LiveData
- **API:** [NewsAPI.org](https://newsapi.org)

## Architecture
UI → ViewModel → Repository → Retrofit (Remote) / Room (Local)

Clean separation of concerns following Android best practices.

## API Setup
This app uses [NewsAPI.org](https://newsapi.org) for live news data.

1. Register at newsapi.org to get a free API key
2. Open `util/Constants.kt`
3. Replace `YOUR_API_KEY_HERE` with your key

## Setup
1. Clone the repo
2. Add your NewsAPI key in `util/Constants.kt`
3. Open in Android Studio
4. Run on emulator or device (API 24+)

## Project Status
🚧 **In Progress** — Core architecture complete, UI polish in progress

## Author
Anushka Kamal
[GitHub](https://github.com/anushkakamal)