# viewer-ward

[中文说明](README.zh-CN.md)

`viewer-ward` is an Android tablet application for a smart ward monitoring
scenario. The app, also referred to as "Wireless Smart Monitor", connects to
wireless monitoring devices and helps display or manage patient physiological
data such as blood oxygen saturation, heart rate, respiratory rate, and related
ward records.

## Features

- Android tablet-side ward monitoring interface
- Bluetooth and USB serial device communication support
- Patient login, user information, care record, and device management screens
- Physiological data display and chart-related utilities
- NFC, camera/QR code, audio recording, MQTT, TensorFlow Lite, and speech
  recognition integrations
- Qianfan LLM integration and Tencent ASR integration through local credentials

## Tech Stack

- Android application module: `app`
- Language: Java and Kotlin
- Build system: Gradle / Android Gradle Plugin
- Android SDK: `compileSdk 34`, `minSdk 27`, `targetSdk 34`
- Package/application id: `com.zosoftware.WIM`
- Main libraries include AndroidX, Material Components, OkHttp, Gson, Fastjson,
  MPAndroidChart, TensorFlow Lite, Paho MQTT, ZXing, Qianfan SDK, and local
  AAR/JAR dependencies under `app/libs`

## Project Structure

```text
.
├── app/
│   ├── build.gradle
│   ├── libs/
│   └── src/
│       ├── androidTest/
│       ├── main/
│       │   ├── java/com/zosoftware/solid/
│       │   ├── res/
│       │   └── assets/
│       └── test/
├── gradle/
├── build.gradle
├── gradle.properties
├── local.properties.example
└── settings.gradle
```

## Requirements

- Android Studio
- JDK 17 or newer
- Android SDK Platform 34
- Gradle Wrapper included in this repository

> Note: Android Gradle Plugin 8.4.0 should be run with a modern JDK. If your
> terminal uses Java 8, Gradle configuration will fail. Configure Android Studio
> or `JAVA_HOME` to use JDK 17.

## Local Configuration

Create your local `local.properties` file from the example:

```powershell
Copy-Item local.properties.example local.properties
```

Then fill in local-only values:

```properties
sdk.dir=C\:\\Users\\YourName\\AppData\\Local\\Android\\Sdk

QIANFAN_ACCESS_KEY=
QIANFAN_SECRET_KEY=
TENCENT_ASR_SECRET_ID=
TENCENT_ASR_SECRET_KEY=
```

Do not commit `local.properties`, signing keys, or credential files. They are
ignored by `.gitignore`.

## Build

Open the project in Android Studio and let Gradle sync, or build from the
terminal:

```powershell
.\gradlew.bat :app:assembleDebug
```

Run unit tests:

```powershell
.\gradlew.bat :app:testDebugUnitTest
```

## Security Notes

This repository should not contain real API keys, signing certificates, access
tokens, or private local configuration. Keep secrets in `local.properties` or in
your own secure environment, and rotate any key that has previously been exposed
in Git history or screenshots.

Ignored sensitive/local files include:

- `local.properties`
- `sign.jks`
- `*.jks`, `*.keystore`, `*.p12`, `*.pem`
- `app/src/main/assets/auth.properties`
- Android Studio and Gradle build output

## Repository

GitHub repository:

```text
https://github.com/Swaggyt98/viewer-ward.git
```
