# QuDroid

Android emulator project. Open this folder in Android Studio to build the app.

## Build locally

- Install Android Studio, Android SDK 36, and JDK 17.
- Open this folder (the folder containing `settings.gradle.kts`).
- Build the standard debug APK with `gradlew.bat assembleStandardDebug` on Windows or `./gradlew assembleStandardDebug` on Linux/macOS.

## Publish to GitHub

Install Git and sign in to GitHub through Git Credential Manager. Run `python run.py` from this folder. It commits and pushes the project to `https://github.com/Zyoo-0X/QuDroid_Beta.git`. The helper `run.py` is intentionally ignored by Git and is not uploaded.

Do not put passwords, access tokens, signing keys, or `keystore.properties` in the repository.
