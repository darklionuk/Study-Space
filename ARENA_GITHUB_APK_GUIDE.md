# Create the StudySpace APK using Arena AI — no Android Studio

This package uses **Arena Agent Mode + GitHub Actions**. A GitHub-hosted Ubuntu runner compiles the APK, so Android Studio and a local Android SDK are not required.

## Why use GitHub?

Arena Agent Mode can work with connected GitHub repositories and run coding tasks in its sandbox. Arena's currently documented Agent Mode upload list does not include ZIP archives. Upload this ZIP into a GitHub repository as a normal repository file, connect the repository to Arena, and let the agent extract it.

## Steps

1. Download `StudySpace-Arena-APK-Build-Kit.zip`.
2. On GitHub, create a new empty repository named `studyspace-android`. Private is recommended.
3. In the repository, choose **Add file → Upload files** and upload this ZIP as one file. Commit it.
4. Open [Arena Agent Mode](https://arena.ai/agent).
5. Connect your GitHub account, enable GitHub for Agent Mode, and select `studyspace-android`.
6. Open `ARENA_AGENT_TASK.md` from this ZIP and paste its complete contents into Arena Agent Mode.
7. The agent extracts the ZIP into the repository root, commits/pushes the Android project and workflow, and checks the GitHub Actions build.
8. After the workflow succeeds, open the GitHub repository → **Actions** → **Build StudySpace Android APK** → latest successful run.
9. Under **Artifacts**, download **StudySpace-debug-APK**. Extract that artifact ZIP to get `app-debug.apk`.
10. Transfer `app-debug.apk` to your Android phone and install it. Android may ask you to allow installs from the browser or file manager.

## What you receive

The workflow produces an installable **debug APK** for testing on your own Android phone. It is not a Play Store-signed release build. The artifact is retained for 14 days.

## Important

- No Android Studio is required.
- A GitHub account and Arena Agent Mode GitHub connection are required.
- Keep the GitHub repository private if preferred.
- Never put Supabase service-role/secret keys in the project or Arena prompt. Use only a publishable client key with Row Level Security.
- The starter is not yet a complete cloud-connected app; the first milestone is a verified APK. Supabase auth, real uploads/downloads, notes persistence and document editing remain implementation tasks.
