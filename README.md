# M-PATRICK OS

Native Android application (Kotlin, Jetpack Compose, Material 3).

- Package: `com.mpatrick.os`
- Min SDK: Android 8.0 (API 26). Target: Android 12 (Infinix Hot 30i).
- Arabic RTL by default, English supported (switch in Settings).

## Features (Day 1)

- Main assistant screen with the Patrick AI identity and avatar.
- Arabic chat interface, message input and send button.
- Session chat history (kept across rotation, cleared with "New conversation").
- Navigation drawer and Settings screen (language, timestamps, glow effects).
- Keyboard-aware layout (`adjustResize` + `imePadding`).
- Offline Patrick AI core (rule-based). No API keys, no paid dependencies.

## Build with Android Studio

1. Install Android Studio (Koala or newer) with the Android SDK for API 34.
2. Open the `M-PATRICK-OS` folder.
3. Let Gradle sync, then press Run or Build > Build APK(s).

The debug APK is written to `app/build/outputs/apk/debug/`.

## Build from the command line

Requirements: JDK 17, Android SDK (platform 34, build-tools), Gradle 8.9.

```bash
# Generate the Gradle wrapper once (creates gradlew and gradle-wrapper.jar)
gradle wrapper --gradle-version 8.9

# Build the debug APK
./gradlew :app:assembleDebug
```

On Windows use `gradlew.bat :app:assembleDebug`.

Set `ANDROID_HOME` (or create `local.properties` with `sdk.dir=...`) so Gradle can find the SDK.

## Continuous integration

`.github/workflows/android-debug.yml` builds the debug APK on every push and pull request.
Download it from the workflow run's **Artifacts** section.

## Project structure

```
app/src/main/java/com/mpatrick/os/
  MainActivity.kt            entry point
  domain/                    models and the Patrick AI engine interface
  data/                      settings persistence (SharedPreferences)
  ui/                        root app, drawer, navigation, ViewModel
  ui/screens/                assistant and settings screens
  ui/components/             avatar, chat bubbles, input bar, drawer content
  ui/theme/                  colors and Material 3 dark theme
  ui/i18n/                   Arabic / English string helper
```

## Next steps

Replace `LocalPatrickEngine` with a remote implementation of `PatrickEngine`. Keep API keys out of source code: load them from a backend or from `local.properties` / CI secrets.
