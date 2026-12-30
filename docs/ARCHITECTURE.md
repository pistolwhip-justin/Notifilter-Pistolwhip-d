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

The app uses Jetpack Compose and Material 3. The app theme applies a black surface palette, white default foreground text, system typography, and Android dynamic dark colors for system-accented controls where available. Section dividers use the shared outline color.

## Shared Android UI standard

Future Android UI work follows Samsung One UI Settings by default: OLED-black page surfaces, rounded dark-grey filled sections without outline borders, system typography and dynamic colors, title/description hierarchy, trailing switches and restrained separators. Existing diagnostic source remains unchanged in this documentation-only phase.

## Diagnostic isolation

The diagnostic branch adds lifecycle/state event collection, local encrypted token storage and explicit user-triggered report upload. Diagnostic reports must remain free of notification contents and secrets. Diagnostic-only components must not be copied into `dev` without a separate decision.
