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

The app uses Jetpack Compose and Material 3. The app theme uses a pure-black page background with rounded dark-grey filled section surfaces and no section outline borders. Primary text is white; supporting descriptions use subdued grey. Typography uses the Android system font and Android dynamic dark colors provide system-accented controls. Short 1dp medium-grey separators divide trailing switch controls from their descriptions where appropriate. Main filter rows present app name, match expression, action and hit count in that order. The enabled switch is trailing and separated by a subtle vertical divider. The main overflow menu provides Edit mode, which supports multi-selection and confirmed bulk deletion; a held three-line handle exposes priority movement controls. Filter creation uses single-column mutually exclusive switch groups.

Each filter stores an optional nullable actionDelayMs value. Room migration 13→14 adds the nullable column with no behavior change for existing filters. When configured, the notification listener holds the matched action in a service-scoped pending-job map. If Android reports that the source notification was removed before the wait expires, the pending job is canceled and a History entry is inserted without calling the hit-registration path. If the notification remains active, the existing action handler and hit-registration path execute after the delay. Canceled entries are not shown in the home-screen log widget.

Filter JSON import parses the full array before writing, normalizes the original upstream action schema (floating-point duration values and parameterized ALERT) to the current model, and performs filter replacement through a Room transaction. Invalid input does not alter existing filters.

## Diagnostic isolation

The diagnostic branch adds lifecycle/state event collection, local encrypted token storage and explicit user-triggered report upload. Diagnostic reports must remain free of notification contents and secrets. Diagnostic-only components must not be copied into `dev` without a separate decision.
