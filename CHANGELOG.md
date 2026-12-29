# Changelog

## Unreleased — One UI styling and import reliability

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
