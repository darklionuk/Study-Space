# StudySpace Android — Product Brief

## One sentence
A secure, cloud-backed, mobile-first university study workspace that keeps every module, lecture file, note, assignment and revision resource in one searchable place.

## Target user
An Information Technology undergraduate managing Y2S1 course materials across AIML, SE, DDD and PS, with the ability to create future semesters and modules.

## Primary value
Stop hunting through nested folders and downloads directories. Open StudySpace, choose a module, and find the right file in seconds.

## Platforms
Native Android first (Android Studio / Kotlin / Jetpack Compose). The existing StudySpace web app is a separate client. Both clients should share the same Supabase backend and schema.

## Non-negotiable principles
1. Cloud data must be real, private and synchronized; never fake success.
2. The app must remain usable on small phone screens.
3. Upload and download must work for common study formats.
4. Module and semester organization must be flexible.
5. Editing must be honest: metadata/notes editing is distinct from editing the content of Word/PDF files.
6. Every user must only access their own records and objects.
7. Build a dependable core before AI features.

## MVP release
- Email/password authentication.
- Semester and module management.
- Private cloud file upload/download.
- Material metadata, search, filters and categories.
- Preview/share/open-with.
- Rename metadata and delete.
- Light/dark/system theme.

## Later releases
- Rich text notes and PDF annotations.
- Assignments, deadlines, reminders and calendar.
- Full-text search inside supported documents.
- Version history and backups.
- AI summaries, flashcards, MCQs and grounded Q&A over uploaded materials.
