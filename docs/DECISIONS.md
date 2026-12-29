# Decision Register

## D-001 — Keep two development tracks separate

**Decision:** Main application development occurs on `dev`; listener-persistence diagnostics remain on `diagnostic/samsung-a15-listener-persistence`.

**Reason:** Diagnostic instrumentation and optional report upload should not silently become part of the normal app.

**Status:** Active.

## D-002 — Main app package identity

**Decision:** Set the `dev` application ID to `co.pistolwhip.notifilter.diag`; retain the existing Kotlin namespace/source packages and helper module identity.

**Reason:** Give the derivative a separate install identity without unnecessary source/package migrations.

**Status:** Implemented in the current phase; artifact verification required.

## D-003 — OLED/system UI styling

**Decision:** Use pure black surfaces, white default text, system typography, dynamic Android system colors for controls where supported, medium-grey 3dp section dividers, and right-aligned switches in place of permission checkboxes.

**Status:** Current phase; device visual verification required.


## D-004 — Samsung One UI Settings visual language

**Decision:** Unless explicitly overridden by the user, Android applications developed or forked and modified for this account use Samsung One UI Settings screens as the default styling reference. This includes page headers and overflow menus, grouped darker-grey surfaces, setting title/description hierarchy, trailing system-colored switches with a subtle separator, and system typography/spacing.

**Reason:** Establish a consistent Android UI standard based on the user's supplied device screenshots.

**Status:** Active; global rule recorded in development protocols Section 7.6.

## D-005 — Safe filter import

**Decision:** Decode and validate the complete JSON filter list before modifying stored filters, then replace the list in a Room transaction. Invalid input must leave existing filters unchanged and be reported in the UI without crashing.

**Reason:** The previous implementation deleted existing filters before attempting to decode the selected file, so malformed or incompatible input could cause data loss and an app crash.

**Status:** Implemented on `dev`; automated and device validation pending.
