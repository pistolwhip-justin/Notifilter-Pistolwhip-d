# Repository Agent Instructions

Before changing this repository, read the current global development protocols at https://github.com/pistolwhip-justin/development-protocols-n-assets/blob/main/DEVELOPMENT_PROTOCOLS.md and the project documents in `docs/`.

- Default development branch: `dev`.
- Diagnostic investigation branch: `diagnostic/samsung-a15-listener-persistence`.
- Keep diagnostic instrumentation isolated from the normal development branch unless explicitly approved.
- Preserve upstream attribution and GPL-3.0 licensing.
- Do not change technical identifiers beyond the explicit package identity decision recorded in `docs/DECISIONS.md`.
- Unless explicitly overridden, follow the global Samsung One UI Settings styling standard (development protocols Section 7.6) for future Android UI changes.
- Update the root README and affected project documents in every phase, including shared documentation on both branches when requested; do not imply branch-specific code changes were shared.
- Never claim that a build, test, installation, or device behavior is verified without evidence.
- Publish Android test APKs through immutable GitHub Releases and verify the source commit, APK, and release metadata.
