# QuDroid

Android emulator project. Open this folder in Android Studio to build the app.

## Build locally

- Install Android Studio, Android SDK 36, and JDK 17.
- Open this folder (the folder containing `settings.gradle.kts`).
- Build the standard debug APK with `gradlew.bat assembleStandardDebug` on Windows or `./gradlew assembleStandardDebug` on Linux/macOS.

## Publish to GitHub

Install Git and sign in to GitHub (Git Credential Manager), then run `python run.py` from this folder.
It commits everything and pushes to `https://github.com/Zyoo-0X/QuDroid_Beta.git` (branch `main`), then verifies that the commit reached GitHub.

- `python run.py -m "message"` - custom commit message
- `python run.py --dry-run` - check only (large files, secrets), no commit or push
- `python run.py --force` - overwrite `main` on GitHub with this folder (`--force-with-lease`)
- No Credential Manager? When GitHub login fails, `run.py` asks for a Personal Access Token (scopes `repo` and `workflow`) and, after a successful push, saves it to `~/.qudroid_github_token` in your user folder - outside this project, so it is never pushed. `python run.py --set-token` replaces it, `python run.py --forget-token` deletes it. `GITHUB_TOKEN` also works.

The helper `run.py` is intentionally ignored by Git and is not uploaded.

Every push to `main` runs the **Android Build** workflow (`.github/workflows/android-build.yml`); the debug APK is attached to the run as the `QuDroid-debug-apk` artifact.

Do not put passwords, access tokens, signing keys, or `keystore.properties` in the repository.
