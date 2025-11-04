# Repository Guidelines

## Project Structure & Module Organization
- `app/`: Android entry point with UI layers, resources, and instrumentation tests under `src/androidTest/java`.
- `application/`: Application services and orchestrators; keep Android-free business workflows here.
- `domain/`: Core domain model, entities, and interfaces shared across modules; restrict Android imports.
- `infrastructure/`: External adapters (Firebase, persistence, network). Mirror interfaces from `domain`.
- Shared configuration resides in root Gradle files. Keep secrets in `local.properties` and never commit credentials.

## Build, Test, and Development Commands
- `./gradlew assembleDebug` builds the debug APK for local installs.
- `./gradlew lint` runs Android lint and static analysis across all modules.
- `./gradlew test` executes JVM unit tests in `src/test/java`.
- `./gradlew connectedAndroidTest` (device/emulator required) runs instrumentation suites in `src/androidTest/java`.

## Coding Style & Naming Conventions
- Kotlin/Java code uses 4-space indentation and Jetpack defaults; enable “Optimize imports on save.”
- Class/package names follow `feature.component` structure (`auth.login`, `core.ui`).
- Prefer immutable data classes and dependency injection (Hilt) once configured; place DI modules in `application`.
- Resource IDs use lowercase snake_case; layout files follow `screen_or_component_state.xml`.
- Run `./gradlew lint` before pushing to keep styling consistent.

## Testing Guidelines
- Use JUnit 4/5 for unit tests in JVM modules; place fixtures under `src/test/java/<package>`.
- Instrumentation tests rely on Espresso; stub external services via fake implementations in `infrastructure`.
- Name tests with intent-first style (`AuthRepositoryTest`, `shouldReturnTokenOnValidCredentials()`).
- Aim for coverage on critical flows (auth, data access). Add CI-friendly assertions—avoid emulator-specific flakiness.

## Commit & Pull Request Guidelines
- Follow Conventional Commits (`feat(auth): init sign in`, `fix(ui): correct padding`) mirroring current history.
- Keep commits scoped to one concern; include Gradle sync or lint fixes alongside the related feature.
- Pull requests must describe the change, test coverage (`./gradlew test`, emulator runs), and include screenshots for UI updates.
- Reference tracking issues with `Closes #id` and call out any config changes (`local.properties`, Firebase setup) for reviewers.
