# 🩸 Blood Donors Management

A real-time Android application designed to bridge the gap between blood donors and patients in urgent need. Built to be fast, reliable, and user-friendly, this app ensures that life-saving information reaches the right people instantly.

## ✨ Key Features

* **Real-Time Donor Dashboard:** View a live-updating list of all available donors.
* **Instant Search & Filter:** Quickly filter donors by specific Blood Groups (e.g., O+, AB-) or geographical areas.
* **Emergency Request Board:** Post urgent blood requirements including patient details, hospital location, and contact numbers.
* **Automated Push Notifications:** Broadcasts background alerts to all registered users the moment a new emergency is posted, ensuring rapid response times.
* **User Authentication & Profiles:** Secure login system with personalized donor profiles.
* **Modern UI/UX:** Clean, intuitive interface utilizing Material Design principles, `CardView`, and `RecyclerView` for smooth scrolling.

## 🛠️ Technology Stack

* **Language:** Java
* **Framework:** Android SDK (Minimum SDK 24+)
* **Database:** [Firebase Realtime Database](https://firebase.google.com/products/realtime-database)
* **Notifications: (Not Ready Yet)** [Firebase Cloud Messaging (FCM)](https://firebase.google.com/products/cloud-messaging)
* **Networking:** [Volley API](https://google.github.io/volley/) for app-to-app push notification triggers
* **Architecture:** MVC pattern with real-time event listeners

## 🚀 Getting Started

To build and run this project locally, follow these steps:

### Prerequisites
* Android Studio (Latest Version)
* A Firebase Account

### Installation

1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/SarafatAlamIrfan/Blood_Donors_Management.git](https://github.com/SarafatAlamIrfan/Blood_Donors_Management.git)
    ```
2.  **Open the project:**
    Launch Android Studio, select `Open`, and navigate to the cloned directory.
3.  **Connect to Firebase:**
    * Create a new project in the [Firebase Console](https://console.firebase.google.com/).
    * Register an Android app with the package name `com.project.blooddonors`.
    * Download the `google-services.json` file and place it in the `app/` directory.
    * Enable **Realtime Database** (set rules to allow read/write for testing).
4.  **Configure Push Notifications:**
    * In the Firebase Console, go to Project Settings > Cloud Messaging.
    * Obtain your FCM Server Key (Legacy or V1 API key depending on your setup).
    * Place the key inside the `RequestBloodActivity.java` file where the `FCM_SERVER_KEY` variable is located.
5.  **Run the App:**
    Sync the Gradle files and press **Run** (Shift + F10) to deploy to an emulator or physical device.

    ## 📲 How to Install the App (Quick Setup)
You can install the app directly on your Android phone right now!

1. Go to the **[Releases](../../releases)** page on this repository.
2. Download the latest `.apk` file to your Android device.
3. Tap the downloaded file to open it.
4. *Note:* If your phone blocks the installation, tap **Settings** and enable **"Install unknown apps"** for your browser.
5. *Note:* If Google Play Protect shows a warning, tap **More details** -> **Install anyway** (this is standard for apps not downloaded from the Play Store).

## 📱 Screenshots
*(Add screenshots of your app here to make your repository stand out! You can drag and drop images directly into GitHub's web editor.)*

| Login Screen | Dashboard | Emergency Board |
| :---: | :---: | :---: |
| <img width="377" height="838" alt="image" src="https://github.com/user-attachments/assets/a95ecadc-d078-449c-b925-b98cbd0b8d61" />
 | <img width="378" height="840" alt="image" src="https://github.com/user-attachments/assets/c79c6d2f-60c3-4f3c-9033-8320803b886f" />
 | <img width="378" height="836" alt="image" src="https://github.com/user-attachments/assets/58999d39-ff5e-47dc-ac42-a6cd0e93d497" />
 | 
