# Testing and Validation

## Automated checks

Run the repository Gradle wrapper from the project root:

```bash
./gradlew --no-daemon testDebugUnitTest testReleaseUnitTest evaluator:test
./gradlew --no-daemon assembleDebug
```

The exact available Gradle tasks should be confirmed against the current wrapper and modules before relying on this command.

## Latest verified test release — 4.16.4

- [GitHub Release page](https://github.com/pistolwhip-justin/Notifilter-Pistolwhip-d/releases/tag/v4.16.4)
- [Direct APK asset](https://github.com/pistolwhip-justin/Notifilter-Pistolwhip-d/releases/download/v4.16.4/Notifilter_Pistolwhipd_v4.16.4.apk)
- Source commit `5792aca6641980adf2f723345562be04e14bdd86` and APK SHA-256 `40de95438dde734d2c0e335870ee151373d12d3ab61d834263fdb1abfa534107`.
- Automated app debug/release unit tests and evaluator tests passed. Build, package ID/label, tag and asset digest checks passed in [GitHub Actions](https://github.com/pistolwhip-justin/Notifilter-Pistolwhip-d/actions/runs/52663010169).

## Artifact checks

For each test release, verify:

- APK exists and is a valid Android package.
- Main app application ID is `co.pistolwhip.notifilter.diag` on `dev`.
- App label is `Notifilter Pistolwhip'd`.
- APK version and release notes agree.
- Release tag resolves to the exact commit used by the build.
- Published asset SHA-256 matches the retrieved APK.

## Physical-device checks

Automated compilation does not verify device behavior. On a target Samsung device, check:

- installation alongside the upstream app (new application ID);
- Settings > Apps and launcher display name;
- One UI Settings-style headers, overflow menus, grouped dark-grey filled surfaces without outline borders, title/description hierarchy, spacing and trailing switches with separators;
- fresh debug install has no demo filters; upgrade cleanup removes the known seeded examples without clearing unrelated user-created filters;
- filter rows show app name, match expression, action and hit count in the requested order; right-side switch and divider spacing match the One UI reference;
- Edit mode shows circular selection controls; select multiple filters, confirm the count in the deletion dialog, cancel once, then confirm and verify only selected filters are deleted;
- long-press the three-line reorder handle and verify filter priority changes persist after leaving/reopening the screen;
- wait-before-action defaults to 00:00:00 and is disabled while off; when enabled, the HH:MM:SS picker is accessible and a positive value is required before proceeding;
- test delayed dismiss/tap/action while the source notification remains active; verify the action fires only after the configured wait;
- remove/dismiss a source notification before the wait expires; verify the action does not fire, one cancellation entry appears in History, and the filter hit count does not increase;
- main header has no logo, smaller title, History action before the three-dot Settings menu;
- app, match-target, action and delay options are single-column exclusive switches, with exactly one active selection per category;
- OLED-black screens, white text, divider styling and system-themed switches;
- black-and-white launcher icon in standard and themed-icon modes;
- notification access, permission prompts and filter behavior;
- export a filter set and import it into a clean test state;
- attempt to import malformed JSON and verify the app remains open and existing filters remain unchanged;
- import a valid current-fork export and verify all filters are restored;
- import a valid original-upstream export containing floating-point action values and the former parameterized ALERT action; verify converted filters retain their expected behavior;
- history, widgets and notification actions;
- listener persistence over an extended period.

Record device model, Android version, test steps and results without recording notification contents.

## Diagnostic branch checks

Capture a diagnostic report while the failure is present and before force-stopping/reopening the app. Confirm that the report is uploaded only after explicit user action and contains no notification payloads or token material.
