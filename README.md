# Codyssey

**Learn programming like a game.** Codyssey is an Android app that turns learning Kotlin and Java into a journey: short lessons on a roadmap, XP and levels, a daily streak and achievements. It works fully offline and syncs lesson content from its own FastAPI backend when one is reachable.

<p align="center">
  <img src="docs/screenshots/demo.gif" width="280" alt="Codyssey demo" />
</p>

| Home | Journey | Lesson | Profile |
|------|---------|--------|---------|
| <img src="docs/screenshots/home.png" width="180"/> | <img src="docs/screenshots/journey.png" width="180"/> | <img src="docs/screenshots/lesson.png" width="180"/> | <img src="docs/screenshots/profile.png" width="180"/> |

**[Download the APK](../../releases/latest)**

## Features

- **Learning paths per language:** Kotlin and Java, each a roadmap of nodes grouped into units (Basics, Control Flow, OOP)
- **Journey map:** hexagon nodes that are locked, current or completed; the current node pulses
- **Lessons:** explanations with code examples in monospace code boxes; completing a lesson unlocks the next node
- **XP, levels and streaks:** XP per lesson, a level derived from XP, and a streak that counts consecutive active days
- **Achievements:** unlocked automatically from your progress
- **Celebration:** an animated popup with the XP you earned when you finish a lesson
- **Light, dark or system theme:** chosen on Profile and saved across app restarts
- **Offline-first:** all content is bundled in the app; a running backend can update lesson content without touching your progress

## Tech stack

| Layer | Tools |
|-------|-------|
| UI | Kotlin, Jetpack Compose, Material 3, Navigation Compose, custom Space Grotesk typography |
| Architecture | MVVM, Repository pattern, use cases, unidirectional data flow, Kotlin Flow / StateFlow |
| DI | Hilt |
| Local data | Room (lessons, roadmap, quests, profile), DataStore Preferences (theme setting) |
| Network | Ktor client, kotlinx.serialization |
| Backend | Python, FastAPI, SQLAlchemy, SQLite, Pydantic |
| Testing | JUnit 4, kotlinx-coroutines-test, hand-written fakes |

## Architecture

```mermaid
flowchart TD
    subgraph UI["UI layer (Jetpack Compose)"]
        S[Screens: Home, Journey, Lesson, Profile]
        VM[ViewModels expose StateFlow]
        S -- events --> VM
        VM -- state --> S
    end

    subgraph Domain["Domain layer"]
        UC[CompleteLessonUseCase]
        SC[Streak rule]
    end

    subgraph Data["Data layer"]
        R[Repositories]
        DB[(Room database)]
        DS[(DataStore: theme)]
        SY[ContentSyncer]
        API[Ktor ContentApiService]
    end

    BE[FastAPI backend<br/>GET /api/v1/quests/id/content]

    VM --> UC
    VM --> R
    UC --> R
    UC --> SC
    R --> DB
    R --> DS
    SY --> API
    SY -- merges content, keeps progress --> DB
    API --> BE
```

- **Single source of truth:** screens never talk to each other. They observe Flows from repositories, so a change anywhere (a completed lesson, a new theme) updates every screen that shows it.
- **Content vs progress:** synced content (titles, lesson text) is merged into Room without overwriting the learner's progress (lesson states, XP, streak).
- **Seed fallback:** the app ships with seed data, so it works on first launch with no network.

## Project structure

```
app/src/main/java/com/example/codyssey/
├── data/        # Room entities and DAOs, repositories, network (Ktor), sync, settings (DataStore)
├── domain/      # repository interfaces, use cases and pure business rules (streak)
├── di/          # Hilt modules
├── model/       # domain models
└── ui/          # Compose screens, components, navigation, theme

backend/app/
├── api/v1/      # FastAPI routers
├── services/    # business logic
├── repositories/# database queries
├── models/      # SQLAlchemy models
├── schemas/     # Pydantic response schemas
└── seed.py      # seeds roadmap nodes and lessons on first start
```

## Running the app

1. Open the project in Android Studio
2. Run the `app` configuration on a device or emulator with Android 8.0 (API 26) or newer

The app works without the backend: all lessons are bundled.

## Running the backend (optional)

```bash
cd backend
python -m venv venv
venv\Scripts\activate        # Windows (macOS/Linux: source venv/bin/activate)
pip install -r requirements.txt
uvicorn app.main:app --reload --host 0.0.0.0
```

The API docs are then at `http://localhost:8000/docs`.

To sync from a phone on the same Wi-Fi, set your computer's local IP in `BASE_URL` in `data/network/api/ContentApiService.kt` and in `res/xml/network_security_config.xml`.

## Tests

Unit tests run on the JVM with no device:

```bash
./gradlew testDebugUnitTest
```

- `StreakCalculatorTest`: same day, next day, missed days, first activity
- `CompleteLessonUseCaseTest`: completing a lesson gives XP and unlocks the next lesson; finishing a node's last lesson completes it and unlocks the next node (with fake repositories)
- `ContentBlockTest`: splitting lesson text into paragraphs and code blocks

## Roadmap

- Multiple-choice exercises after each lesson
- Python learning path
- Deployed backend with HTTPS
- Activity history and monthly badges

## Author

**Apoorva Sahu**, B.Tech CSE student. [GitHub](https://github.com/theapoorvasahu)
