# Build and Release

## Build

Use the committed Gradle wrapper and GitHub Actions. The main branch test APK is a sideload/debug-signed test build, not a production or Play Store release.

```bash
./gradlew --no-daemon testDebugUnitTest evaluator:test
./gradlew --no-daemon assembleDebug
```

## Current diagnostic release state

The last diagnostic test build documented on this branch is 4.15.1. The diagnostic uploader still contains a former repository slug according to the last code review; do not rely on a new diagnostic report upload until the uploader target is corrected and tested. This documentation-only phase does not alter or republish the diagnostic APK.

## Release requirements

- Use a dedicated versioned GitHub Actions workflow for each version.
- Build only from committed source.
- Run automated tests alongside APK assembly.
- Use the exact source commit as the release tag target and verify the tag mapping.
- Publish the APK as a GitHub Release asset; do not commit APKs to the repository.
- Never overwrite an existing version or release asset.
- State signing type, version, material changes and device-only checks in release notes.
- In chat, provide the actual checksum-verified APK attachment, the verified direct asset URL and the GitHub Release page.

The diagnostic branch may require uninstalling an earlier diagnostic build when signing identities differ. Do not imply that this is required for the main development APK without checking its signing identity.
