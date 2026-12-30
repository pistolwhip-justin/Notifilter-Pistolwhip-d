# 🔕 Notifilter Pistolwhip'd — Take Back Your Notifications

![Android](https://img.shields.io/badge/Platform-Android-3DDC84?logo=android&logoColor=white)&nbsp;&nbsp;![Kotlin](https://img.shields.io/badge/Built%20with-Kotlin-7F52FF?logo=kotlin&logoColor=white)&nbsp;&nbsp;![License](https://img.shields.io/badge/License-GPL--3.0-blue.svg)&nbsp;&nbsp;![Fork](https://img.shields.io/badge/Repository-Custom%20Fork-1f425f.svg)

Your notification shade shouldn't feel like another inbox you have to manage. **Notifilter Pistolwhip'd** gives you control over which notifications deserve your attention and what happens to the ones that don't.

This is a focused development fork of [BURG3R5/NotiFilter](https://github.com/BURG3R5/NotiFilter). Upstream attribution and GPL-3.0 licensing are preserved.

## 🎭 What is it?

An Android application that monitors notifications and applies user-defined filters and actions. Rules can target notifications using regular expressions, specific apps and schedules.

## ⚙️ Features

- 🎯 Notification filters using regular expressions and app targeting.
- 🛠️ Actions including dismiss, tap, delay, batch, mute, alert, replace, read aloud and DND control.
- ⏰ Schedules, cooldowns and an optional per-filter wait-before-action timer (hours, minutes and seconds). If the original notification disappears before the timer expires, the action is canceled and recorded in history without increasing the filter hit count.
- 🧾 Notification history, including canceled delayed actions.
- 🗂️ Multi-select filter editing and deletion, plus press-and-hold reorder mode.
- 📱 Home-screen widgets.
- 📂 JSON import/export with validation before replacement and transactional filter updates; imports support the original upstream floating-point action values and current fork exports.
- 🧹 Test builds no longer seed demo filters; legacy demo entries from earlier debug installs are removed once when detected.
- 🔐 Local-first processing; diagnostic reporting is isolated to its dedicated branch.

Feature availability depends on Android version, granted permissions and the configured action.

## 🖤 Current app identity and appearance

| Setting | Value |
|---|---|
| Application name | Notifilter Pistolwhip'd |
| Main development application ID | `co.pistolwhip.notifilter.diag` |
| Minimum Android | Android 10 (API 29) |
| Target / compile SDK | 36 |
| UI | Samsung One UI Settings layout, OLED-black page surfaces, grouped dark-grey settings, white text, system typography |
| Controls | One UI-style trailing switches, separators and Android dynamic system colors |
| Section groups | Rounded dark-grey filled surfaces with no outline borders |

The application ID intentionally differs from upstream so the fork can be installed separately. The existing Kotlin namespace is retained. The default Android design reference is Samsung One UI Settings: page headers and overflow menus, grouped dark-grey surfaces without outline borders, setting-title/description hierarchy, trailing system-colored switches with separators, and system typography/spacing. The filter list shows app, match content, action and hit count in that order, with a right-side enable switch; tapping a filter opens its editor. The overflow menu's Edit mode supports multi-select deletion and press-and-hold reorder controls.

## 📲 Install

Latest test build: [Notifilter Pistolwhip'd 4.16.4 APK](https://github.com/pistolwhip-justin/Notifilter-Pistolwhip-d/releases/download/v4.16.4/Notifilter_Pistolwhipd_v4.16.4.apk) ([release notes](https://github.com/pistolwhip-justin/Notifilter-Pistolwhip-d/releases/tag/v4.16.4)). Previous and future test builds are listed on the [GitHub Releases](https://github.com/pistolwhip-justin/Notifilter-Pistolwhip-d/releases) page. Test/debug-signed APKs are for sideloading and are not production or Play Store releases.

After installation, grant notification access. Some filter actions require additional permissions or Android system settings.

## 🧰 Build from source

The repository includes the Gradle wrapper:

```bash
./gradlew --no-daemon testDebugUnitTest evaluator:test
./gradlew --no-daemon assembleDebug
```

Open the project in Android Studio for the full IDE workflow. APK outputs are under `app/build/outputs/apk/`.

## 🗂️ Repository layout

```text
app/             # Android application and Compose UI
evaluator/       # Notification matching/evaluation logic
helper/          # Standalone helper module
metadata/        # Upstream distribution metadata and historical changelogs
docs/            # Project overview, requirements, architecture, plan and validation
diagnostics/     # Diagnostic report submissions on the diagnostic branch
AGENTS.md        # Repository-specific agent instructions
CHANGELOG.md     # Fork development changes
README.md        # Project entry point
```

## 🧪 Development tracks

- `dev` — main application development and user-facing changes.
- [`diagnostic/samsung-a15-listener-persistence`](https://github.com/pistolwhip-justin/Notifilter-Pistolwhip-d/tree/diagnostic/samsung-a15-listener-persistence) — isolated diagnostic instrumentation for listener persistence failures.

The diagnostic branch gathers evidence. It does not claim a root-cause fix or automatic recovery. Keep diagnostic-only code and upload instructions out of the main app unless separately approved.

## 🔐 Privacy

The base application processes notification and filter data locally. Diagnostic reports are a separate, explicitly user-triggered workflow and must not include notification contents or credentials. See [privacy.md](privacy.md) and the branch-specific documentation.

## 📚 Project documentation

- [Project overview](docs/PROJECT_OVERVIEW.md)
- [Requirements](docs/REQUIREMENTS.md)
- [Architecture](docs/ARCHITECTURE.md)
- [Development plan and readiness gates](docs/DEVELOPMENT_PLAN.md)
- [Testing and validation](docs/TESTING.md)
- [Decision register](docs/DECISIONS.md)
- [Build and release procedure](docs/RELEASE.md)
- [Agent instructions](AGENTS.md)

## 📜 License and acknowledgments

This fork follows the upstream [GNU GPL v3.0](license). The original application is maintained by [BURG3R5](https://github.com/BURG3R5/NotiFilter); this repository preserves upstream notices and attribution.

## ⚠️ Important notes

- Notification access is required for filtering.
- Android and manufacturer background restrictions can affect long-running listener services.
- A successful CI build does not prove that installation, UI appearance or long-duration behavior has been verified on a physical device.
- Do not treat the diagnostic investigation as a fix unless evidence supports that conclusion.

---

**Last updated:** 2026-12-30
