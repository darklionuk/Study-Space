# StudySpace — Arena AI / AI Coding Agent Build Prompt

You are a senior Android engineer and product designer. Build a polished, maintainable, native Android application named **StudySpace** for a university IT student.

## Product objective

StudySpace is a personal university study hub. The student currently stores lecture slides, tutorials, lab sheets, assignments, notes, and past papers in many different folders. The app must organize everything by academic year, semester, and module, and make it easy to find, preview, edit, upload, download, and manage study resources.

This is an Android-native app. Do not build a web app, do not use a WebView, and do not wrap the existing React/Electron app.

## Project constraints

- Language: Kotlin.
- UI: Jetpack Compose + Material 3.
- Architecture: MVVM, repository pattern, Kotlin coroutines and Flow.
- Min SDK: 26 or higher.
- Package name: `com.studyspace.app`.
- App name: StudySpace.
- Backend: Supabase (Auth, PostgreSQL/PostgREST and private Storage).
- Use the Supabase Kotlin SDK compatible with the versions already declared in `app/build.gradle.kts`, or update dependencies only when necessary.
- The SQL schema is in `supabase/schema.sql`.
- Keep the project buildable in Android Studio.
- Never place a Supabase service-role/secret key in the Android app. Use only the project URL and publishable/anon key. Enforce user data access with Row Level Security.
- Preserve the package name, app identity, and overall product requirements.

## Target audience and academic structure

The first configured study period is:
- Year: 2
- Semester: 1
- Modules:
  - AIML — Artificial Intelligence & Machine Learning
  - SE — Software Engineering
  - DDD — DDD (use this module code; allow the student to edit the full module title)
  - PS — PS (use this module code; allow the student to edit the full module title)

Do not hard-code the app to only four modules. Users must be able to create academic years, semesters and modules later, and move to Y2S2, Y3S1, etc.

## Required app navigation

Use a modern bottom navigation bar:
1. Home
2. Modules
3. Library
4. Notes
5. Planner

Provide a settings/profile destination accessible from the top bar or profile section.

## Required screens and behaviour

### 1. Authentication
- Supabase email/password registration and sign-in.
- Sign out.
- Restore the signed-in session after the app restarts.
- Friendly validation and actionable error messages.
- Handle expired sessions and offline/network errors gracefully.
- Never log passwords, access tokens, or secret keys.

### 2. Home dashboard
- Greeting and current academic period.
- Summary cards: module count, total study materials, notes count, upcoming tasks.
- Module shortcuts.
- Recently uploaded/opened materials.
- Upcoming assignment/exam reminders.
- Quick actions: upload, create note, add task.
- Empty states that guide the student through setup.

### 3. Module manager
- Create, view, edit, archive and delete modules.
- Module code, full title, color and semester.
- Module detail page with category shortcuts.
- Categories: Lecture Slides, Tutorials, Assignments, Lab Materials, Study Notes, Past Papers, Reference.
- Confirm before destructive actions.
- Do not delete child files silently; explain the effect.

### 4. Study material library
- Upload one or multiple files using Android Storage Access Framework / Photo Picker where appropriate.
- Support PDF, DOC, DOCX, PPT, PPTX, XLS, XLSX, TXT, images, ZIP and other common study formats.
- Upload to the user's private Supabase Storage folder, e.g. `{userId}/{uuid}-{safeFileName}`.
- Save metadata to the `materials` table after upload succeeds.
- If metadata insertion fails after upload, clean up the orphaned object and show a retry message.
- Download files with a visible progress indicator.
- Open supported files with Android share/open-with intents.
- Rename display title and change category without renaming the storage object.
- Delete metadata and storage object safely.
- Search by title, filename, module code and category.
- Filter by academic year, semester, module, category and file type.
- Sort by recent, name, module and size.
- Show file type, size and last modified/uploaded date.
- Provide recently opened and favorites/bookmarks.
- Never show a fake “cloud synced” state when the backend is not configured.

### 5. Document viewer and editing
- PDF preview inside app.
- PDF search, zoom, page navigation and annotation/highlighting where feasible.
- For DOCX/PPTX/XLSX, provide a clear “Open with” or integrated ONLYOFFICE option; do not claim to edit office formats unless real editor integration is implemented.
- Provide a rich-text notes editor using a maintained Android-compatible editor or a well-designed Compose editor.
- Autosave notes with explicit saved/saving/error state.
- Version history for notes and document metadata.
- Never overwrite the original uploaded file without confirmation; keep a revision or replacement workflow.

### 6. Notes
- Create, edit, delete and search notes.
- Associate notes with a module and optionally with a lecture material.
- Rich text formatting: headings, bold, italic, bullets, numbered lists, links and images.
- Autosave safely.
- Export/share notes as PDF where practical.

### 7. Planner
- Assignments, coursework, quizzes, exams and study sessions.
- Title, module, due date/time, priority, description and status.
- Calendar and list views.
- Mark complete.
- Notifications/reminders with user permission.
- Sort upcoming and overdue tasks.

### 8. Search
- One global search across modules, material metadata, notes and tasks.
- Debounce typing.
- Highlight matching text.
- Display useful empty and error states.

### 9. Appearance and accessibility
- Light theme, dark theme and system default.
- Material 3 visual language.
- Modern, premium, clean visual design.
- Rounded cards, consistent spacing, readable typography and restrained color.
- Support small phones and large phones/tablets.
- Respect font scaling and screen readers.
- No clipped text, horizontal scrolling or tiny action targets.

## Backend schema and security

Use `supabase/schema.sql` as a starting point. Implement the missing tables for:
- academic_years / semesters (or a clean equivalent)
- notes
- planner_tasks
- bookmarks/favorites
- document revisions if appropriate

Every user-owned row must have a user ID and correct Row Level Security policies. Every storage object must live under the authenticated user ID folder. Keep the bucket private. Use signed URLs or authenticated downloads, not public files.

## Technical implementation requirements

- MVVM with ViewModels and repositories.
- Separate UI, domain and data layers where practical.
- Kotlin serialization for network models.
- Coroutines for all I/O; never block the main thread.
- Handle loading, empty, success and error states on every data screen.
- Use Android Storage Access Framework for document selection.
- Use WorkManager for reliable background sync/uploads only where justified.
- Use Room as an offline cache if implementing offline-first behaviour.
- Add unit tests for repository/business logic and basic UI tests for navigation.
- Add useful comments to security-sensitive and non-obvious logic.
- Do not place Supabase keys or passwords in source control.
- Add a `.gitignore` for `local.properties`, signing files and secrets.

## Build sequence

Work in this order and keep the app compiling after each milestone:

1. Inspect this starter project and explain your implementation plan briefly.
2. Run a Gradle sync and build the current project; fix issues before adding features.
3. Refactor to MVVM and implement navigation/theme/state.
4. Implement Supabase auth and session handling.
5. Implement module CRUD against Supabase.
6. Implement private cloud upload/download/delete and material metadata.
7. Implement search/filter/preview and edit metadata.
8. Implement notes and planner.
9. Add tests, error handling, accessibility and responsive layouts.
10. Run `assembleDebug` and tests. Fix all compiler/build errors.

If a feature cannot be fully implemented in the current pass, build a clearly labeled functional placeholder and report what remains. Do not fake cloud uploads, document editing, AI features or sync.

## Acceptance criteria

The app is ready for its first usable release only when:
- It opens and runs on an Android emulator and a physical Android device.
- The user can register/sign in and sign out.
- The user can create and manage modules.
- The user can upload at least PDF, DOCX and PPTX files to private cloud storage.
- Uploaded material metadata appears in the correct module.
- The user can search and filter materials.
- The user can download a file and open/share it.
- The user can edit material display title/category and delete it.
- Light, dark and system themes work.
- One user's files and records are inaccessible to another user.
- The Gradle debug build succeeds.

Start by inspecting the supplied project files if a GitHub repository or project workspace is connected. If no project files are available in the Arena workspace, create a fresh Android Studio project that follows this specification and uses the package name above. Treat the Compose starter UI in the supplied ZIP as the design direction. Do not replace the native Android requirement with an unrelated web app or WebView.
