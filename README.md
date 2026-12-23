<h1 align="center">Smart Assistive Navigation System</h1>

<h3 align="center">
AI-Powered Real-Time Obstacle Detection for Visually Impaired Users
</h3>

<p align="center">
  <img src="https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white" alt="Android"/>
  <img src="https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin"/>
  <img src="https://img.shields.io/badge/TensorFlow_Lite-FF6F00?style=for-the-badge&logo=tensorflow&logoColor=white" alt="TensorFlow Lite"/>
  <img src="https://img.shields.io/badge/Computer_Vision-0078D4?style=for-the-badge" alt="Computer Vision"/>
</p>

<p align="center">
  <a href="#-project-overview">Overview</a> •
  <a href="#-application-screenshots">Screenshots</a> •
  <a href="#-key-features">Features</a> •
  <a href="#-technology-stack">Technologies</a> •
  <a href="#-system-architecture">Architecture</a> •
  <a href="#-installation-and-setup">Installation</a>
</p>

---

## 📌 Project Overview

The **Smart Assistive Navigation System** is an Android-based
assistive technology application designed to help visually
impaired users identify obstacles in their surroundings.

The application combines **Computer Vision, Machine Learning
and Android Development** to detect objects in real time
using a smartphone camera.

It processes camera frames using TensorFlow Lite and provides
audio warnings and vibration feedback when relevant obstacles
are detected.

The application is designed to perform object detection
locally on the device without requiring an active internet
connection.

---

## 📸 Application Screenshots

The following screenshots from the project report illustrate
the application's object detection interface in different
real-world environments.

<table align="center">
  <tr>
    <th align="center">Staircase</th>
    <th align="center">Bench</th>
    <th align="center">Traffic Light</th>
  </tr>
  <tr>
    <td align="center">
      <img src="screenshots/stairs.jpeg" width="250" alt="Detection overlay on outdoor stairs"/>
    </td>
    <td align="center">
      <img src="screenshots/bench.jpeg" width="250" alt="Detection overlay on an outdoor bench"/>
    </td>
    <td align="center">
      <img src="screenshots/traffic-light.jpeg" width="250" alt="Detection overlay on a traffic signal"/>
    </td>
  </tr>
  <tr>
    <td align="center">Outdoor Staircase</td>
    <td align="center">Outdoor Furniture</td>
    <td align="center">Traffic Signal</td>
  </tr>
</table>

### Detection Highlights

- **Staircase:** Detection overlay displayed over outdoor steps.
- **Bench:** Detection overlay displayed around outdoor furniture.
- **Traffic Light:** Detection overlay displayed around a traffic signal.

The green bounding boxes illustrate the regions identified
by the application during testing.

---

## 🎯 Problem Statement

Visually impaired individuals may experience difficulty
identifying obstacles such as vehicles, furniture and people
in their surroundings.

This project explores how smartphone-based computer vision
can provide additional environmental awareness through
audio and haptic feedback.

### Proposed Solution

- Capture live camera frames using CameraX.
- Detect objects using TensorFlow Lite.
- Identify obstacles within the central detection zone.
- Prioritize detected objects based on position and apparent size.
- Generate spoken warnings and vibration alerts.
- Perform machine learning inference directly on the device.

---

## ✨ Key Features

| Feature | Description |
|---------|-------------|
| 🎥 Real-Time Detection | Detects objects through a live camera feed |
| 🔊 Voice Assistance | Provides spoken warnings using Text-to-Speech |
| 📳 Haptic Feedback | Generates vibration alerts based on warning levels |
| 🎯 Zone-Based Detection | Focuses on obstacles within the central viewing area |
| 🧠 Machine Learning | Performs on-device object detection using TensorFlow Lite |
| 📱 Offline Functionality | Processes camera frames without cloud-based inference |
| ⚡ Frame Rate Management | Targets 5–10 FPS to manage resource usage |
| 🔒 Privacy | Processes camera frames locally |
| 👁️ Visual Overlay | Displays detection results for testing and debugging |

---

## 🛠️ Technology Stack

<p align="center">
  <img src="https://skillicons.dev/icons?i=kotlin,androidstudio,tensorflow,git,github" alt="Development technologies"/>
</p>

| Category | Technology |
|----------|------------|
| Programming Language | Kotlin |
| Platform | Android |
| Development Environment | Android Studio |
| Machine Learning Framework | TensorFlow Lite |
| Object Detection API | TensorFlow Lite Task Vision API |
| Camera Framework | CameraX |
| Object Detection Models | EfficientDet Lite0 / SSD MobileNet V1 |
| Voice Assistance | Android Text-to-Speech |
| Haptic Feedback | Android Vibration API |
| User Interface | XML |
| Version Control | Git and GitHub |
| Minimum SDK | API 24 |
| Target SDK | API 34 |

---

## 🏗️ System Architecture

```mermaid
flowchart TD
    A[Smartphone Camera] --> B[CameraX]
    B --> C[Camera Frame Processing]
    C --> D[TensorFlow Lite Object Detection]
    D --> E[Object Classification]
    E --> F[Danger Analyzer]
    F --> G{Obstacle in Central Zone?}
    G -->|No| B
    G -->|Yes| H[Warning Level Analysis]
    H --> I[Text-to-Speech Alert]
    H --> J[Vibration Feedback]
    D --> K[Visual Detection Overlay]

    style A fill:#2563eb,color:#ffffff
    style B fill:#2563eb,color:#ffffff
    style C fill:#0891b2,color:#ffffff
    style D fill:#ea580c,color:#ffffff
    style E fill:#7c3aed,color:#ffffff
    style F fill:#7c3aed,color:#ffffff
    style G fill:#ca8a04,color:#ffffff
    style H fill:#dc2626,color:#ffffff
    style I fill:#15803d,color:#ffffff
    style J fill:#15803d,color:#ffffff
    style K fill:#0891b2,color:#ffffff
```

### Architecture Components

| Component | Responsibility |
|-----------|----------------|
| CameraX | Captures live camera frames |
| ObjectDetectorHelper | Performs machine learning inference |
| DangerAnalyzer | Filters and prioritizes detected obstacles |
| MainActivity | Manages application lifecycle and camera integration |
| OverlayView | Displays detection results |
| Feedback System | Generates audio and vibration alerts |

---

## ⚙️ How It Works

### Step 1 — Camera Initialization

The application initializes CameraX and captures live
camera frames at a resolution of 640 × 480.

### Step 2 — Object Detection

TensorFlow Lite processes camera frames and identifies
objects supported by the selected machine learning model.

### Step 3 — Zone-Based Filtering

The application analyzes objects located within the
central 33%–66% of the camera frame width.

This helps prioritize obstacles directly in front
of the camera.

### Step 4 — Warning Analysis

The Danger Analyzer evaluates the position and apparent
size of detected objects to determine the warning level.

### Step 5 — User Feedback

The application generates audio and vibration alerts
to communicate detected obstacles.

---

## 🚨 Warning Mechanism

| Warning Type | Condition | Feedback |
|--------------|-----------|----------|
| Standard Warning | Object detected in central zone | 100 ms vibration |
| High-Priority Warning | Object occupies more than 30% of the screen | 500 ms vibration |
| Voice Warning | Relevant obstacle detected | Spoken notification |

### Example Voice Notifications

- "Person in front"
- "Vehicle in front"

> Apparent object size is used as a proximity indicator.
> It does not provide an accurate physical distance measurement.

---

## 🔍 Supported Object Categories

| Category | Objects |
|----------|---------|
| People | Person |
| Vehicles | Car, Bus, Truck, Motorcycle |
| Cycles | Bicycle |
| Furniture | Chair, Dining Table |
| Other Obstacles | Supported objects within the detection zone |

Detection capabilities depend on the selected
TensorFlow Lite model.

---

## 📂 Project Structure

```text
Smart-Assistive-Navigation-System/
│
├── app/
│   └── src/
│       └── main/
│           ├── java/
│           │   └── com/
│           │       └── example/
│           │           └── obstaclewarning/
│           │               ├── MainActivity.kt
│           │               ├── ObjectDetectorHelper.kt
│           │               ├── DangerAnalyzer.kt
│           │               └── OverlayView.kt
│           │
│           ├── res/
│           │   ├── layout/
│           │   │   └── activity_main.xml
│           │   └── values/
│           │
│           └── assets/
│               └── *.tflite
│
├── screenshots/
│   ├── stairs.jpeg
│   ├── bench.jpeg
│   └── traffic-light.jpeg
│
├── build.gradle
├── settings.gradle
├── SETUP_INSTRUCTIONS.md
└── README.md
```

### Source Code Explanation

| File | Purpose |
|------|---------|
| `MainActivity.kt` | Application initialization and camera management |
| `ObjectDetectorHelper.kt` | TensorFlow Lite model integration |
| `DangerAnalyzer.kt` | Obstacle filtering and warning prioritization |
| `OverlayView.kt` | Drawing detection results on the screen |
| `activity_main.xml` | Application user interface |
| `assets/` | TensorFlow Lite model storage |
| `screenshots/` | Application demonstration images |
| `build.gradle` | Project build configuration |
| `SETUP_INSTRUCTIONS.md` | Additional setup instructions |

---

## 📋 System Requirements

- Android Studio
- Android 7.0 or higher
- Android device with camera support
- TensorFlow Lite object detection model
- Camera permission
- Text-to-Speech support
- Vibration support for haptic alerts

---

## 💻 Installation and Setup

### 1. Clone the Repository

```bash
git clone https://github.com/marellasiva/Smart-Assistive-Navigation-System.git
```

### 2. Navigate to the Project

```bash
cd Smart-Assistive-Navigation-System
```

### 3. Open in Android Studio

- Launch Android Studio.
- Select Open Project.
- Select the project directory containing the Gradle settings.
- Allow Gradle synchronization to complete.

### 4. Configure the Machine Learning Model

Download a compatible TensorFlow Lite object detection model.

Supported model options include:

- EfficientDet Lite0
- SSD MobileNet V1

Place the model file inside:

```text
app/src/main/assets/
```

Ensure the model filename matches the filename configured
in the source code.

Refer to [Setup Instructions](SETUP_INSTRUCTIONS.md)
for additional configuration details.

### 5. Build and Run

- Connect an Android device.
- Select the connected device in Android Studio.
- Build and run the application.
- Grant camera permission when prompted.

---

## 📱 Application Demonstration

To demonstrate the application in a controlled environment:

1. Launch the application.
2. Grant camera permission.
3. Keep the smartphone stationary.
4. Introduce a supported object into the camera frame.
5. Observe the detection overlay.
6. Check the audio notification and vibration feedback.
7. Move the object outside the central detection zone
   and observe the response.

---

## 🧪 Testing Scenarios

The following scenarios can be used to evaluate the application.

| Test Scenario | Expected Result |
|---------------|-----------------|
| Camera permission granted | Camera preview starts |
| Camera permission denied | Application handles unavailable camera access |
| Person detected in central zone | Appropriate voice warning |
| Object outside central zone | Central-zone warning is suppressed |
| Large obstacle detected | High-priority vibration alert |
| Internet connection disabled | Local object detection remains functional |
| Multiple objects detected | Relevant obstacles are prioritized |

These are proposed test cases. Actual results should be
recorded after testing on a physical device.

---

## 📊 Technical Configuration

| Parameter | Configuration |
|-----------|---------------|
| Camera Resolution | 640 × 480 |
| Target Processing Rate | 5–10 FPS |
| Detection Zone | 33%–66% of frame width |
| Standard Vibration | 100 ms |
| High-Priority Vibration | 500 ms |
| Inference Mode | On-device |
| Internet Requirement | No internet required for local inference |
| Minimum Android Version | Android 7.0 |
| Target SDK | API 34 |

Actual performance may vary depending on device hardware,
lighting conditions and the selected model.

---

## 💡 Technical Concepts Demonstrated

- Android application development using Kotlin
- Machine learning model integration
- Real-time camera frame processing
- Computer vision and object detection
- Conditional filtering and prioritization
- Text-to-Speech integration
- Haptic feedback implementation
- Android activity lifecycle management
- Accessibility-focused application design
- Offline machine learning inference
- Resource and performance management

---

## ⚠️ Current Limitations

- Detection accuracy may decrease in poor lighting.
- Object recognition depends on the trained model.
- Apparent object size cannot reliably measure physical distance.
- Processing speed varies across Android devices.
- Objects outside the camera's field of view cannot be detected.
- Some obstacles, stairs and surface changes may go undetected.

This application is an educational assistive technology
prototype. It should not be relied upon for independent
navigation or used as a replacement for established mobility
aids.

---

## 🚀 Future Enhancements

- [ ] Multilingual voice assistance
- [ ] Improved low-light object detection
- [ ] Depth estimation and distance measurement
- [ ] GPS-based navigation integration
- [ ] Customizable vibration patterns
- [ ] Voice-controlled application settings
- [ ] Improved battery optimization
- [ ] Expanded object detection categories
- [ ] Automated testing and performance benchmarking
- [ ] Accessibility testing with user feedback

---

## 🔧 Troubleshooting

If the application encounters an issue:

1. Verify the TensorFlow Lite model location.
2. Confirm that the model filename matches the source code.
3. Check camera permissions.
4. Verify Gradle synchronization.
5. Review Android Studio Logcat.
6. Filter Logcat messages using `ObjectDetector`.

Refer to [Setup Instructions](SETUP_INSTRUCTIONS.md)
for additional troubleshooting information.

---

## 🤝 Contributing

Contributions, suggestions and improvements are welcome.

1. Fork the repository.
2. Create a feature branch.
3. Implement and test your changes.
4. Commit your changes.
5. Submit a pull request.

Please follow Kotlin coding conventions and maintain
accessibility and offline functionality.

---

## 📄 License

This project is provided for educational and assistive
technology purposes.

---

## 👨‍💻 Maintainer

### Marella Siva

MCA Student | Java Full Stack Developer

Dayananda Sagar University, Bengaluru

<p>
  <a href="https://github.com/marellasiva"><img src="https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white" alt="GitHub"/></a>
  <a href="https://www.linkedin.com/in/marellasiva/"><img src="https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white" alt="LinkedIn"/></a>
  <a href="https://marellasiva.github.io/"><img src="https://img.shields.io/badge/Portfolio-2EA44F?style=for-the-badge&logo=googlechrome&logoColor=white" alt="Portfolio"/></a>
</p>

---

<p align="center">
  <b>Building technology that improves accessibility and environmental awareness.</b>
</p>

<p align="center">
  If you find this project useful, consider giving it a ⭐
</p>
