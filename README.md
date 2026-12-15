# StudySpace Android — Native Starter

This is the native Android companion for StudySpace. It is a Kotlin + Jetpack Compose Android Studio project, not a web wrapper.

## What's included

- Native Material 3 Compose app shell
- Home dashboard with Y2S1 overview
- AIML, SE, DDD and PS module examples
- Modules, Library, Notes and Planner navigation
- Light/dark theme toggle
- Example material list and search UI
- Supabase Kotlin SDK dependencies pre-declared
- Supabase SQL schema with private Storage bucket and basic Row Level Security
- `ARENA_AI_PROMPT.md`: detailed implementation prompt for an AI coding assistant

## Important implementation status

This is an AI-ready native starter, not a completed cloud-connected production app. The screens currently use sample data. Supabase authentication, cloud CRUD, actual file uploads/downloads, persistent notes, document editing and planner synchronization still need implementation. The included Arena AI prompt tells your coding agent exactly what to build next.

## Open in Android Studio

1. Extract the ZIP.
2. Open Android Studio.
3. Choose **Open** and select the extracted `StudySpace-Android` folder.
4. Use JDK 17 or newer.
5. Allow Gradle to download the required Android/Compose dependencies.
6. Create or select an Android emulator (API 26 or newer) or connect your Android phone with USB debugging enabled.
7. Press **Run**.

The project uses Android Gradle Plugin 8.13.2 and Gradle 8.13. The included `gradlew` and `gradlew.bat` scripts bootstrap Gradle 8.13 if needed.

## Use with Arena AI

Arena.ai now provides **Agent Mode**, which can plan multi-step work, write files and use a bash sandbox. That makes it a suitable place to ask an agent to generate and iterate on the Android project. It is still not a replacement for Android Studio's Android emulator/device test workflow.

Recommended workflow:

1. Open https://arena.ai/agent and start Agent Mode.
2. Open `ARENA_AI_PROMPT.md` from this project and paste its complete contents into the agent task.
3. Ask the agent to create a complete Android Studio project using Kotlin + Jetpack Compose and to run Gradle build/tests in its workspace.
4. If you want the agent to modify this exact starter rather than generate from the specification, connect a GitHub repository containing the extracted project. Arena's Agent Mode can work on a repository copy and return changes through a branch/pull request.
5. Download the agent workspace as a ZIP (or pull the returned GitHub branch), open it in Android Studio, and run it on an emulator or your phone.

Arena's Agent Mode documentation lists supported direct uploads such as Markdown, text, HTML, CSS, JavaScript and JSON; ZIP and Kotlin source files are not listed in that upload-format list. Therefore, pasting the Markdown build prompt or connecting a GitHub repository is the practical path for Arena Agent Mode. Keep passwords, Supabase secret/service-role keys and private personal files out of prompts and agent sessions.

The Android Studio project in this ZIP can also be opened and built directly without Arena.

## Supabase setup

1. Create a Supabase project.
2. Open `supabase/schema.sql` in Supabase SQL Editor and run it.
3. In Android Studio, open the project-level `local.properties` file and add the following lines (do not commit this file):
   ```
   SUPABASE_URL=https://YOUR-PROJECT.supabase.co
   SUPABASE_PUBLISHABLE_KEY=YOUR_PUBLISHABLE_KEY
   ```
4. Ask the coding agent to wire these values into the Supabase client using local Gradle properties/BuildConfig or a safer configuration mechanism. Do not embed a service-role key in the Android app.

The Supabase Kotlin SDK is declared as a dependency for the implementation phase. See the official quickstart at https://supabase.com/docs/guides/getting-started/quickstarts/kotlin.

## Compatibility notes

- Minimum Android API level: 26 (Android 8.0).
- Compile/target SDK: 36.
- JDK: 17+.
- Internet access is declared in `AndroidManifest.xml`.
- First Gradle sync requires internet access to fetch dependencies.

## Build from terminal

Windows PowerShell:
```powershell
.\gradlew.bat :app:assembleDebug
```

Linux/macOS:
```bash
chmod +x ./gradlew
./gradlew :app:assembleDebug
```

Debug APK path after successful build:
`app/build/outputs/apk/debug/app-debug.apk`

## Current limitations

- Sample module/material data is in-memory only.
- The upload action explains the cloud integration milestone instead of pretending to upload.
- Notes are a draft UI, not yet persisted.
- Planner is a placeholder.
- DOCX/PDF content editing is not implemented yet; implement PDF annotation and an office editor integration as separate milestones.

## Build an APK using Arena AI (no Android Studio)

Read `ARENA_GITHUB_APK_GUIDE.md` and paste `ARENA_AGENT_TASK.md` into Arena Agent Mode after connecting a GitHub repository. The included `.github/workflows/android-apk.yml` builds the debug APK on GitHub Actions and uploads the `StudySpace-debug-APK` artifact. You do not need Android Studio or a local Android SDK.
