# Build and Release

## Build

Use the committed Gradle wrapper and GitHub Actions. The main branch test APK is a sideload/debug-signed test build, not a production or Play Store release.

```bash
./gradlew --no-daemon testDebugUnitTest evaluator:test
./gradlew --no-daemon assembleDebug
```

## Current candidate

- Published development test release: `4.16.4` (`versionCode` 42).
- Release page: https://github.com/pistolwhip-justin/Notifilter-Pistolwhip-d/releases/tag/v4.16.4
- Direct APK: https://github.com/pistolwhip-justin/Notifilter-Pistolwhip-d/releases/download/v4.16.4/Notifilter_Pistolwhipd_v4.16.4.apk
- Source commit: `5792aca6641980adf2f723345562be04e14bdd86`.
- APK SHA-256: `40de95438dde734d2c0e335870ee151373d12d3ab61d834263fdb1abfa534107`.
- Automated `testDebugUnitTest`, `testReleaseUnitTest`, and `evaluator:test` passed; APK assembly, package ID/label checks, release publication, tag-to-source mapping, and asset digest verification passed.
- Physical A17 interaction and migration verification remains pending.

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
