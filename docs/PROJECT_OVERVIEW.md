# Project Overview

## Purpose

Notifilter Pistolwhip'd is a derivative development fork of [BURG3R5/NotiFilter](https://github.com/BURG3R5/NotiFilter), an Android notification-filtering application. The project preserves the upstream notification-filtering behavior while providing a separately branded application identity and a controlled place for focused development.

## Repository tracks

| Branch | Purpose |
|---|---|
| `dev` | Main application development and user-facing changes |
| `diagnostic/samsung-a15-listener-persistence` | Isolated instrumentation for investigating notification-listener persistence failures |

The diagnostic branch is an investigation track, not proof of a fix. Keep its additional reporting/upload behavior isolated. The main development branch uses Samsung One UI Settings as its default visual reference and avoids debug-only sample filter seeding.

## Platform

- Android; minimum API 29.
- Kotlin, Gradle, Jetpack Compose and Material 3.
- GitHub is the source-control and APK release platform.
- The upstream project is licensed under GPL-3.0; preserve its license and notices.

## Current identity

The `dev` application ID is `co.pistolwhip.notifilter.diag`. The user-facing application name is **Notifilter Pistolwhip'd**. The diagnostic branch retains its separately documented package/build identity until a specific diagnostic-branch change is authorized.

The current filter-management phase adds multi-select Edit mode, confirmed bulk deletion, press-and-hold reorder controls, and an optional per-filter HH:MM:SS wait before action. A pending action is canceled if the original notification disappears during the wait; the cancellation is recorded in History without increasing hits.
