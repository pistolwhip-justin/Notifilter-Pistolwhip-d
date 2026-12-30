# Changelog

## 4.16.4 — Filter editing and wait-before-action (test release)

- Reordered saved filter information to app name, match expression, action and hit count.
- Moved the enable switch and divider closer to the right edge; removed individual filter overflow menus.
- Renamed the main overflow action to Edit and added multi-select deletion with a selected-count confirmation.
- Added a three-line press-and-hold reorder handle with priority movement controls.
- Added an optional HH:MM:SS Wait before action setting with a Samsung Clock-inspired wheel picker.
- Pending actions are canceled when the source notification disappears before the wait expires; cancellation is logged in History without incrementing hit counts.

## Previous unreleased — One UI filter management and import compatibility

- Replaced outlined section cards with dark-grey filled One UI surfaces on OLED black.
- Reduced the main app title, removed the logo beside it, and moved Settings into a three-dot overflow menu after the History action.
- Replaced filter-row expansion with tap-to-edit and a trailing enable/disable switch; bulk deletion is available in main-screen Edit mode.
- Kept priority adjustment available from the main overflow menu, with per-filter move controls while adjusting.
- Converted app, match-target, action and delay choices to single-column, mutually exclusive trailing switches.
- Removed debug demo-data seeding and added a one-time cleanup for the known seeded filter examples in existing test installations.
- Added compatibility decoding for original upstream JSON exports, including legacy floating-point action durations and the former parameterized ALERT action.

## Previous unreleased — One UI styling and import reliability

- Changed the main app bar to solid OLED black.
- Changed the launcher icon background from purple to black while retaining its white foreground and monochrome adaptive layer.
- JSON imports now decode before mutation and replace filters transactionally; invalid files show an error instead of crashing or deleting the existing filters.
- Added a clear import-failure message.

## Previous phase — derivative identity and OLED UI

- Main app application ID changed to `co.pistolwhip.notifilter.diag`.
- User-facing name set to `Notifilter Pistolwhip'd`.
- OLED-black theme, system typography and dynamic system colors introduced.
- Permission checkboxes replaced with right-aligned switches.
- Section divider styling standardized.
- Monochrome adaptive icon layer confirmed in launcher resources.
- Project documentation established and synchronized across development tracks.

Historical upstream changelog entries remain in `metadata/en-US/changelogs/`.
