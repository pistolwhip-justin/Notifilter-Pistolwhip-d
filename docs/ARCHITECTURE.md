# Architecture Notes

## Application modules

- `app/`: Android application, Compose UI, notification listener, persistence, widgets, permissions and application configuration.
- `evaluator/`: notification/filter evaluation logic.
- `helper/`: standalone notification helper application/module.
- `metadata/`: upstream distribution metadata, store text, changelogs and screenshots.

## Main app identity

The `app` module keeps the existing Kotlin namespace and source package structure while its Android application ID is `co.pistolwhip.notifilter.diag`. This separation is intentional: changing the installed package identifier does not require moving Kotlin source files or renaming Room schema package paths.

The `helper` module has its own independent application ID and is not included in the main app identity change.

## UI

The app uses Jetpack Compose and Material 3. The app theme uses a pure-black page background with rounded dark-grey filled section surfaces and no section outline borders. Primary text is white; supporting descriptions use subdued grey. Typography uses the Android system font and Android dynamic dark colors provide system-accented controls. Short 1dp medium-grey separators divide trailing switch controls from their descriptions where appropriate. Main filter rows use a right-aligned enabled switch, tap-to-edit behavior and a contextual overflow menu. Filter creation uses single-column mutually exclusive switch groups.

Filter JSON import parses the full array before writing, normalizes the original upstream action schema (floating-point duration values and parameterized ALERT) to the current model, and performs filter replacement through a Room transaction. Invalid input does not alter existing filters.

## Diagnostic isolation

The diagnostic branch adds lifecycle/state event collection, local encrypted token storage and explicit user-triggered report upload. Diagnostic reports must remain free of notification contents and secrets. Diagnostic-only components must not be copied into `dev` without a separate decision.
