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


## D-006 — No demo data in test installations

**Decision:** Remove automatic debug demo-data seeding. For existing debug installations, perform a one-time, narrowly scoped cleanup of the known seeded filter signatures only when enough of the sample set is present to identify it as the old demo dataset. Preserve unrelated filters and notification history.

**Reason:** The seeded examples were appearing as user filters on installation and confusing test results.

**Status:** Implemented on `dev`; fresh-install and upgrade behavior pending device verification.

## D-007 — Backward-compatible upstream filter import

**Decision:** Accept both current fork exports and original upstream exports. Normalize the original action model's floating-point duration values to the current whole-number representation and map the former parameterized ALERT action to the current ALERT singleton before decoding. Validate the entire file before transactional replacement.

**Reason:** Original upstream exports were incorrectly rejected because the current fork changed several action parameter types and removed ALERT's duration parameter.

**Status:** Implemented on `dev`; automated and device validation pending.

## D-008 — One UI filter-list interaction

**Decision:** Filter rows no longer expand. Tapping a row opens its editor; a trailing switch controls enabled state. Individual filter overflow menus are removed. Bulk deletion is handled through the main overflow menu's Edit mode; replacement-channel settings remain accessible from the editor/settings flow. Filter/action history controls are removed from the expanded icon row.

**Reason:** Match the requested One UI Settings interaction model and reduce the main list's action clutter.

**Status:** Implemented on `dev`; physical-device visual verification pending.


## D-009 — Filled One UI section surfaces

**Decision:** Section groups use rounded dark-grey filled surfaces on the pure-black page, with no outline border. Where a separator is needed inside a group, use a subtle 1dp medium-grey line rather than a thick 3dp border.

**Reason:** The latest Settings screenshot clarifies that the grey belongs to the section background, not its outline.

**Status:** Implemented on `dev`; A17 visual verification pending.


## D-010 — Wait-before-action cancellation semantics

**Decision:** A filter may optionally wait for a configured HH:MM:SS duration after a matching notification arrives and before applying its selected action. If the source notification disappears before the wait expires, cancel the pending action, add a cancellation entry to in-app History, and do not increment the filter's hit count.

**Reason:** Actions that operate on a notification must not run after the notification they target has expired or otherwise disappeared. The history entry preserves visibility of the cancellation without counting it as a successfully applied filter hit.

**Status:** Implemented on `dev`; automated tests and release build passed. Physical-device validation pending.
