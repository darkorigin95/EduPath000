# EduPath

Offline-first Android Education Platform.

## Current Status

Phase 0 — Foundation.

Included in this stage:

- Gradle Kotlin DSL project setup
- Jetpack Compose + Material 3
- Navigation Compose with placeholder screens
- Light/dark follow-system theme
- English and Amharic core string resources
- GitHub Actions Android CI
- Debug APK build, unit test, and lint checks

Features such as Room offline lessons, quizzes, downloads, authentication,
cloud sync, and AI tutor are not implemented yet and will be added in later
phases.

## Build

This repository intentionally does not commit binary wrapper files yet.
GitHub Actions builds with Gradle directly.

To build locally after installing Gradle 8.9+ and JDK 17:

```bash
gradle wrapper
./gradlew assembleDebug
