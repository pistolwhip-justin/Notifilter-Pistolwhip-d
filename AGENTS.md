# Repository Agent Instructions

Before changing this repository, read the current global development protocols at https://github.com/pistolwhip-justin/development-protocols-n-assets/blob/main/DEVELOPMENT_PROTOCOLS.md and the project documents in `docs/`.

- Default development branch: `dev`.
- Diagnostic investigation branch: `diagnostic/samsung-a15-listener-persistence`.
- Keep diagnostic instrumentation isolated from the normal development branch unless explicitly approved.
- Preserve upstream attribution and GPL-3.0 licensing.
- Do not change technical identifiers beyond the explicit package identity decision recorded in `docs/DECISIONS.md`.
- Unless explicitly overridden, apply the global Samsung One UI Settings styling standard (global protocol Section 7.6) across Android screens, including rounded grey-filled sections without outline borders, trailing system-colored switches and separators.
- Do not seed debug/test installations with demo filters or notification history; preserve user data when cleaning old demo content.
- Filter import must support current and original upstream exports, validate before mutation, and replace filters transactionally.
- Optional wait-before-action uses the persisted filter duration; if the source notification disappears before the wait expires, cancel the action, add a History entry, and do not increment hits.
- Main-screen Edit mode supports multi-select confirmed deletion and priority reorder controls; preserve the requested filter summary order and One UI right-side control spacing.
- Shared project documentation must be synchronized on `dev` and `diagnostic/samsung-a15-listener-persistence` without copying branch-specific application code or identities.
- Update the root README and affected project documents in every phase.
- Never claim that a build, test, installation, or device behavior is verified without evidence.
- Publish Android test APKs through immutable GitHub Releases and verify the source commit, APK, and release metadata.
