# Development Plan

Development is phase-based. A phase is complete only when its implementation, tests, documentation and release/readiness checks are verified.

## Completed / current baseline

- Upstream application fork established.
- `dev` and diagnostic investigation branches maintained independently.
- Diagnostic branch collected lifecycle evidence; the available reports did not establish a confirmed root cause.

## Current phase — derivative identity and OLED UI (dev branch only)

This diagnostic branch receives shared documentation maintenance only in this phase. Its application source, package identity and diagnostic instrumentation are unchanged. The global Samsung One UI Settings styling standard is recorded for future Android UI work, but no visual changes are implied here. Do not infer that the dev-branch UI/package changes are present in a diagnostic APK.

### Main branch scope

- Set application ID to `co.pistolwhip.notifilter.diag`.
- Apply the `Notifilter Pistolwhip'd` user-facing name.
- Apply OLED black surfaces, white default text, system typography, Android system colors for controls, 3dp medium-grey dividers, and right-aligned switches in place of checkboxes.
- Provide monochrome adaptive launcher icon metadata.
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

## Deferred

- Root-cause correction for listener persistence.
- Any listener auto-restart or recovery behavior.
- Merging diagnostic instrumentation into the main app.
