# Development Plan

Development is phase-based. A phase is complete only when its implementation, tests, documentation and release/readiness checks are verified.

## Completed / current baseline

- Upstream application fork established.
- `dev` and diagnostic investigation branches maintained independently.
- Diagnostic branch collected lifecycle evidence; the available reports did not establish a confirmed root cause.

## Completed baseline — derivative identity and OLED UI

### Main branch scope

- Set application ID to `co.pistolwhip.notifilter.diag`.
- Apply the `Notifilter Pistolwhip'd` user-facing name.
- Apply OLED black surfaces, white default text, system typography, Android system colors for controls, 3dp medium-grey dividers, and right-aligned switches in place of checkboxes.
- Provide monochrome adaptive launcher icon metadata and black/white launcher background treatment.
- Correct the colored main-screen app bar so it is OLED black.
- Make JSON filter import safe: validate before mutation, replace filters transactionally, and show a non-crashing error for invalid input.
- Apply the shared Samsung One UI Settings styling protocol as the default Android design reference.
- Update the README and supporting project documents.

### Shared repository documentation scope

- Maintain current documentation on both `dev` and `diagnostic/samsung-a15-listener-persistence`.
- Keep branch-specific behavior and package identities distinct.
- Correct stale repository links and instructions.

### Readiness gate

- CI build completes and produces an installable APK.
- Automated tests pass.
- APK package ID and label are verified from the artifact.
- Release tag points to the exact source commit.
- UI appearance, permissions and install/upgrade behavior remain subject to physical-device verification unless such tests are explicitly recorded.
- Exercise valid export/import round trips and malformed/unsupported JSON imports; verify existing filters remain intact after a failed import.
- Inspect launcher icon in both standard and themed-icon modes on a Samsung device.

## Completed phase — One UI filter management and legacy import compatibility

**Status:** Main-branch implementation and documentation were delivered in test release 4.16.3; A17 visual and behavior verification remains a user test.

### Scope

- Replace section outlines with rounded dark-grey filled surfaces on OLED black.
- Remove debug demo-data seeding and clean known demo filters once on existing debug installations.
- Support original upstream JSON exports as well as current fork exports, including legacy numeric action parameters.
- Redesign the main header, history/menu order, filter list rows, contextual delete action and trailing enable switch.
- Convert app/match/action/delay selection options to single-column exclusive switches.
- Update README and project documents to match the delivered behavior.

### Readiness gate

- Unit/evaluator tests pass, including original-export compatibility and malformed JSON rejection.
- Release workflow completes and publishes the APK against its exact source commit.
- Verify fresh install contains no demo filters and an upgraded test installation removes known demo entries without clearing unrelated filters.
- Verify current and original upstream JSON imports, failed import preservation, exclusive option switches, filter enable/disable, edit-on-tap, deletion menu, header and card styling on the A17.

## Deferred

- Root-cause correction for listener persistence.
- Any listener auto-restart or recovery behavior.
- Merging diagnostic instrumentation into the main app.


## Current phase — filter editing, priority management and wait-before-action

**Status:** Test release 4.16.4 published; automated checks passed. Physical A17 verification remains pending.

### Scope

- Present saved filter information in the order app name, matched title/content expression, action and hit count.
- Move the enable switch and separator toward the right edge while preserving One UI spacing.
- Remove individual filter overflow menus and rename the main overflow action to Edit.
- Add circular multi-select controls, a bulk-delete icon in the former History position, and an OK/Cancel confirmation showing the selected filter count.
- Replace the enabled switch with a three-line press-and-hold reorder handle in Edit mode; allow priority changes.
- Add the optional Wait before action switch at the top of the Action step, with an HH:MM:SS duration control defaulting to 00:00:00 and a Samsung Clock-inspired wheel modal.
- Require a positive duration while the wait option is enabled.
- Cancel a pending action if its source notification disappears before the wait ends; record the cancellation in History without incrementing hits.
- Update documentation on both development branches and the global Android styling protocol.

### Readiness gate

- Room migration from schema 13 to 14 succeeds and existing filter data remains intact.
- Existing JSON exports without actionDelayMs still import; new exports preserve configured durations.
- Automated app and evaluator tests pass.
- Waited actions execute only after the configured duration while the source notification remains active.
- Notification removal cancels the pending action, writes one History entry, and leaves hit counts unchanged.
- Multi-select deletion, confirmation/cancel, priority reorder and filter-list ordering pass on-device checks.
- Versioned release workflow builds from the exact committed source and publishes a checksum-verified APK.
- Physical A17 validation remains explicitly pending until tested by the user.
