# 💬 Chat App — Multi-Module Real-Time Messaging (Android)

![Kotlin](https://img.shields.io/badge/Kotlin-Native_Android-7F52FF?style=flat-square&logo=kotlin&logoColor=white)
![Architecture](https://img.shields.io/badge/Architecture-Multi--Module_Clean_+_MVVM-4f46e5?style=flat-square)
![DI](https://img.shields.io/badge/DI-Dagger_Hilt_(KSP)-6366f1?style=flat-square)
![Firebase](https://img.shields.io/badge/Firebase-Auth_&_Firestore-FFCA28?style=flat-square&logo=firebase&logoColor=black)

<p align="center">
  <img src="docs/screenshots/chat-app-showcase.png" alt="Chat App Real-Time Firebase Showcase" width="100%" />
</p>

**Chat App** is a scalable, **multi-module** real-time messaging Android application built with **Kotlin**, **Firebase (Auth & Cloud Firestore)**, **Dagger Hilt**, **Clean Architecture + MVVM**, and **Navigation Component (SafeArgs)**. Designed for instant 1-on-1 and categorized group room communication with decoupled feature modules (`:app`, `:auth`).

---

## ✨ Key Features

- **Modular Authentication (`:auth`):** Dedicated authentication module backed by Firebase Auth with clean role/session onboarding.
- **Categorized Group Rooms & 1-on-1 Chat:** Create, browse, and join topic rooms (Movies, Music, Sports, Tech) with instant message delivery.
- **Real-Time Firestore Sync:** Live message streaming powered by Cloud Firestore listeners and Kotlin Coroutines.
- **Clean Architecture & DI:** Strict separation between `domain` (models, DI, use cases), `data` (repository implementations, ViewModels), and `ui` (chat, dashboard, home, notifications).
- **Polished UI:** DataBinding, Navigation SafeArgs, Lottie animations, CircleImageView, and SwipeLayout gestures.

---

## 🏗️ Tech Stack (`140 Kotlin Files`, `14 Layouts`)

| Component | Stack |
|---|---|
| **Language & UI** | Kotlin, Android SDK 35, XML DataBinding, Material Design, Lottie |
| **Architecture** | Multi-Module Clean Architecture, MVVM, LiveData, Coroutines |
| **Dependency Injection** | Dagger Hilt with KSP |
| **Navigation** | Jetpack Navigation Component + SafeArgs |
| **Backend** | Firebase BoM, Firebase Auth, Cloud Firestore |

---

## 🚀 Getting Started

1. Clone the repository and open in **Android Studio**.
2. Add your Firebase `google-services.json` files inside `app/` and `auth/`.
3. Sync Gradle and run on an Android device or emulator.

---

## 👨‍💻 Author
**Osama Abdelnabi Rushdi** — Mobile App Developer  
[GitHub](https://github.com/Osama-Abdel-Nabi-Rushdi) • [Portfolio](https://osama-abdel-nabi-rushdi.github.io) • [osamaabdelnabi242@gmail.com](mailto:osamaabdelnabi242@gmail.com)

