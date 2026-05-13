# Karunada-Vanya (ಕರುನಾಡ-ವನ್ಯ) 🌿🐅

[![Platform](https://img.shields.io/badge/Platform-Android-green.svg)](https://developer.android.com/)
[![Kotlin](https://img.shields.io/badge/Kotlin-1.9%2B-blue.svg)](https://kotlinlang.org/)
[![AI](https://img.shields.io/badge/AI-Gemini%20Flash-purple.svg)](https://aistudio.google.com/)

**Karunada-Vanya** is a state-of-the-art Android application designed to foster co-existence between humans and wildlife in Karnataka. It serves as an educational hub for the state's rich biodiversity and a real-time community alert system to prevent human-wildlife conflict.

---

## ✅ Accomplishments (What's Done)

### 📖 **Wildlife Wiki**
*   **30+ Species Cataloged**: Detailed information on Mammals, Birds, Reptiles, and Trees of Karnataka.
*   **Bilingual Support**: Fully localized in English and Kannada.
*   **Full Offline Support**: Access the entire species library without an internet connection.
*   **Search & Filter**: Fast search using SQLite FTS4 and category-based filtering.

### 🚨 **Real-time Movement Alerts**
*   **Community-Driven Reports**: Users can report sightings (Elephants, Leopards, etc.) with taluk/village details.
*   **Regional Filtering**: View alerts specifically for your taluk to stay informed about local movements.
*   **Spam Prevention**: Integrated flagging system to hide inaccurate or abusive reports automatically.

### 🤖 **Vanya AI Chat**
*   **Intelligent Assistant**: Powered by Google Gemini AI to answer any query about Karnataka's wildlife.
*   **Context-Aware**: Remembers conversation history for natural, multi-turn dialogue.
*   **Retry Resilience**: Built-in exponential backoff to handle network fluctuations and rate limits.

### 🛡️ **Co-existence Guide**
*   **Safety Instructions**: Practical "Do's and Don'ts" for interacting with different animal species.
*   **Emergency Integration**: One-tap dialing for Forest Dept (1926), Ambulance, and Wildlife SOS.
*   **Danger Classification**: Clear visual indicators for species danger levels.

### 🔊 **Nature's Library**
*   **Forest Sounds**: High-quality audio tracks of animal calls and forest ambient sounds.
*   **Clean Architecture**: Built using MVVM, Hilt (DI), and Repository patterns for scalability.

---

## 🚀 Roadmap (What's Next)

- [ ] **Interactive Maps**: Visualize wildlife alerts on a dynamic map with heatmaps for high-activity zones.
- [ ] **Image Recognition**: Integrated camera feature to identify species using on-device ML or Gemini Vision.
- [ ] **Push Notifications**: Real-time push alerts for high-priority wildlife movements in the user's vicinity.
- [ ] **Community Forums**: A space for wildlife enthusiasts to share photos and conservation stories.
- [ ] **Expanded Library**: Target 100+ species including rare flora and endemic insects of the Western Ghats.

---

## 🛠️ Technical Stack

- **UI**: XML with Material Design 3 (M3) components.
- **Async**: Kotlin Coroutines & Flow for reactive data streams.
- **Persistence**: Room Database (SQLite) + DataStore for preferences.
- **DI**: Hilt (Dagger) for dependency injection.
- **Networking**: Retrofit 2 & OkHttp 4.
- **AI**: Gemini Pro/Flash API integration.
- **Backend**: Firebase Realtime Database & Cloud Messaging.

---

## ⚙️ Setup & Configuration

### 1. API Keys
Create a `local.properties` file in the root directory (this file is git-ignored for security) and add:
```properties
gemini.api.key=YOUR_GEMINI_API_KEY
```

### 2. Firebase
1. Create a project in [Firebase Console](https://console.firebase.google.com).
2. Download `google-services.json` and place it in the `app/` folder.
3. Enable Realtime Database and FCM.

### 3. Assets
Place your high-resolution images in `res/drawable` and audio files in `res/raw`.

---

## 📜 Project Status
This project was developed as part of the **MindMatrix VTU Internship 2026**. It has undergone a major cleanup to remove authentication friction, transitioning to a guest-first frictionless experience.

---

*“Protecting Karnataka's Wildlife Together — ಒಟ್ಟಾಗಿ ಕರುನಾಡ ವನ್ಯಜೀವಿಗಳನ್ನು ರಕ್ಷಿಸೋಣ”*
