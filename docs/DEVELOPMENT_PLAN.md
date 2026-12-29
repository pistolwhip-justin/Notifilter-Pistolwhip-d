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

## Current phase — One UI filter management and legacy import compatibility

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
