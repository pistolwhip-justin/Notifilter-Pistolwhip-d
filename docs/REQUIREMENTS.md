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
- Section separators use subtle medium grey 1dp lines where needed; section cards themselves have no outline border and use a dark-grey fill.
- Permission checkboxes are replaced by right-aligned Material switches; granted permissions are represented as enabled and unavailable for toggling.
- Launcher icon uses a black-and-white treatment and provides a monochrome layer for system themed icons.
- App screens follow the Samsung One UI Settings visual pattern unless a screen-specific requirement overrides it: Settings-style page header and overflow menu, section headings above grouped dark-grey surfaces, setting title/description hierarchy, trailing system-colored switches separated by a short vertical divider, system typography and consistent margins/spacing.
- The main screen header uses solid OLED black.
- Filter JSON import validates the entire payload before replacing existing filters, performs replacement atomically, and reports invalid imports without crashing or deleting current filters.
- Import accepts exports from the original upstream app as well as current fork exports, including legacy floating-point duration values and the former parameterized ALERT action.
- Debug/test builds must not insert sample filters or sample notification history on a fresh installation. Existing known demo filter entries from earlier test builds are cleaned once without clearing unrelated user-created filters.
- Filter-list cards use filled dark-grey surfaces without outline borders. Tapping a filter opens its editor; an enabled-state switch is aligned to the right of its title.
- Filter rows show app name, matched title/content expression, filter action, and hit count in that order. The enable switch is placed at the far right with a separated vertical divider and reduced right inset.
- Individual filter overflow menus are removed. The main overflow menu's Edit mode shows circular selection controls; selecting filters exposes a bulk-delete action in the former History position. Deletion requires an OK/Cancel confirmation that states the selected count.
- In Edit mode, the enable switch is replaced by a three-line reorder handle. Touch-and-hold enters reorder controls for changing filter priority.
- The main screen has no leading app-logo icon, uses a smaller app title, shows History before a three-dot Settings menu, and uses the overflow menu for navigation.
- Filter creation choices (app, match target, action, and delay mode) use full-width single-column rows with trailing system-colored switches. Each exclusive category has one selected option at a time; selecting another option moves the active state to it.
- The Action step begins with a Wait before action switch and a visible HH:MM:SS duration control, defaulting to 00:00:00 and disabled while the switch is off. Enabling it requires a positive duration before the user can continue. The duration modal uses a Samsung Clock-inspired hours/minutes/seconds wheel.
- The wait duration is applied after a matching notification arrives and before the selected action executes. If the source notification disappears before the wait expires, cancel the action, add a cancellation entry to History, and do not increment the filter's hit count.

## Diagnostic branch

The diagnostic branch remains an evidence-gathering build for notification-listener persistence. It must not be described as a fix until a reproducible cause and corrective behavior are demonstrated. Its report schema, upload flow, privacy limits, package identity, and signing/install requirements must be documented separately.
