# Project Requirements

## Shared requirements

1. Preserve core upstream notification-filtering behavior unless a change is explicitly requested.
2. Maintain clear separation between the main development branch and diagnostic investigation branch.
3. Keep notification payloads private; diagnostic telemetry must not record notification titles, text, or content.
4. Preserve upstream attribution, license notices, and GPL-3.0 terms.
5. Keep build, test, release, compatibility, and known-limitations documentation accurate.

## Main development branch — current phase

- Application ID: `co.pistolwhip.notifilter.diag`.
- System-visible and in-app product name: `Notifilter Pistolwhip'd`.
- App surfaces use an OLED-black (#000000) background and white default text.
- Typography uses the Android/system default font family.
- Android dynamic system colors are used for Material controls where supported.
- Section dividers use medium grey with 3dp thickness.
- Permission checkboxes are replaced by right-aligned Material switches; granted permissions are represented as enabled and unavailable for toggling.
- Launcher icon uses a black-and-white treatment and provides a monochrome layer for system themed icons.
- App screens follow the Samsung One UI Settings visual pattern unless a screen-specific requirement overrides it: Settings-style page header and overflow menu, section headings above grouped dark-grey surfaces, setting title/description hierarchy, trailing system-colored switches separated by a short vertical divider, system typography and consistent margins/spacing.
- The main screen header uses solid OLED black.
- Filter JSON import validates the entire payload before replacing existing filters, performs replacement atomically, and reports invalid imports without crashing or deleting current filters.

## Diagnostic branch

The diagnostic branch remains an evidence-gathering build for notification-listener persistence. It must not be described as a fix until a reproducible cause and corrective behavior are demonstrated. Its report schema, upload flow, privacy limits, package identity, and signing/install requirements must be documented separately.
