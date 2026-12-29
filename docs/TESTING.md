# Testing and Validation

## Automated checks

Run the repository Gradle wrapper from the project root:

```bash
./gradlew --no-daemon testDebugUnitTest evaluator:test
./gradlew --no-daemon assembleDebug
```

The exact available Gradle tasks should be confirmed against the current wrapper and modules before relying on this command.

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
- One UI Settings-style headers, overflow menus, grouped settings surfaces, title/description hierarchy, spacing and trailing switches with separators;
- OLED-black screens, white text, divider styling and system-themed switches;
- black-and-white launcher icon in standard and themed-icon modes;
- notification access, permission prompts and filter behavior;
- export a filter set and import it into a clean test state;
- attempt to import malformed JSON and verify the app remains open and existing filters remain unchanged;
- import a valid export and verify all filters are restored;
- history, widgets and notification actions;
- listener persistence over an extended period.

Record device model, Android version, test steps and results without recording notification contents.

## Diagnostic branch checks

Capture a diagnostic report while the failure is present and before force-stopping/reopening the app. Confirm that the report is uploaded only after explicit user action and contains no notification payloads or token material.
