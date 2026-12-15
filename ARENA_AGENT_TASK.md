# ARENA AGENT TASK — Build StudySpace APK without Android Studio

You are an autonomous coding agent. The required final deliverable is an actual downloadable Android APK produced by a successful build. The user does NOT want to use Android Studio.

## Repository preparation

The repository may initially contain this archive: `StudySpace-Arena-APK-Build-Kit.zip`.

1. Inspect the repository using bash.
2. Extract the archive to a temporary directory:
   `mkdir -p /tmp/studyspace-src && unzip -q -o StudySpace-Arena-APK-Build-Kit.zip -d /tmp/studyspace-src`
3. The archive contains a top-level `StudySpace-Android` directory. Copy its contents, including hidden files and `.github`, into the repository root:
   `cp -a /tmp/studyspace-src/StudySpace-Android/. .`
4. Remove the uploaded ZIP from the repository.
5. Confirm `app/`, `settings.gradle.kts`, `build.gradle.kts`, and `.github/workflows/android-apk.yml` are at the repository root.

## Build requirements

- Required output: installable debug APK at `app/build/outputs/apk/debug/app-debug.apk`.
- Do not require Android Studio.
- Use Java 17, Gradle 8.13 and Android SDK platform 36.
- Try a sandbox build if Java and Android SDK tools are available:
  `./gradlew :app:assembleDebug --no-daemon --stacktrace`
- If the sandbox lacks Android SDK packages or cannot compile Android apps, use the included GitHub Actions workflow. Commit and push the extracted project and workflow to the Arena-connected GitHub working branch so GitHub Actions builds the APK on an Ubuntu hosted runner.
- The workflow uploads the APK as `StudySpace-debug-APK`.
- Inspect the Actions/check result. If the build fails, read the logs, fix the root cause, commit/push the fix, and repeat until the workflow succeeds.
- Do not claim an APK exists unless the successful build and uploaded artifact are verified.
- Do not stop after generating source code. APK artifact creation is the primary completion criterion.

## App requirements

Preserve the supplied native Android app identity and Kotlin/Jetpack Compose implementation. Do not create a web app or WebView wrapper.

The starter includes Y2S1 sample module spaces (AIML, SE, DDD, PS), dashboard, library, notes/planner navigation and light/dark theme. Fix compiler/build errors while retaining useful screens.

Do not fake cloud operations. If Supabase credentials are absent, clearly label cloud actions as not configured. Never put a Supabase service-role key, password or private credential in source. Retain the private bucket and Row Level Security model.

## Final response

After a successful build, state that the debug APK build passed and tell the user exactly where to download the `StudySpace-debug-APK` artifact in GitHub Actions. Clearly list remaining placeholder features. If no APK artifact was produced, explain the exact blocker and do not claim completion.
