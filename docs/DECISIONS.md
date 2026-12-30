# Decision Register

## D-001 — Keep two development tracks separate

**Decision:** Main application development occurs on `dev`; listener-persistence diagnostics remain on `diagnostic/samsung-a15-listener-persistence`.

**Reason:** Diagnostic instrumentation and optional report upload should not silently become part of the normal app.

**Status:** Active.

## D-002 — Main app package identity

**Decision:** Set the `dev` application ID to `co.pistolwhip.notifilter.diag`; retain the existing Kotlin namespace/source packages and helper module identity.

**Reason:** Give the derivative a separate install identity without unnecessary source/package migrations.

**Status:** Implemented on `dev`; artifact verification required. The diagnostic branch retains its existing package identity.

## D-003 — OLED/system UI styling

**Decision:** Use pure black surfaces, white default text, system typography, dynamic Android system colors for controls where supported, medium-grey 3dp section dividers, and right-aligned switches in place of permission checkboxes.

**Status:** Current phase; device visual verification required.


## D-004 — Shared Samsung One UI styling standard

**Decision:** Unless the user specifies otherwise, Android applications developed or forked and modified use Samsung One UI Settings as the default visual reference.

**Reason:** Establish consistent native-feeling Android styling across projects using the user's supplied screenshots.

**Status:** Active; global protocol Section 7.6, version 1.2.3.

## D-005 — Keep diagnostic application code isolated

**Decision:** The current diagnostic documentation refresh does not change diagnostic source, package identity, instrumentation or APK. Dev-branch application changes must not be represented as present in the diagnostic build.

**Reason:** Preserve separation between evidence-gathering and normal application development.

**Status:** Active.
