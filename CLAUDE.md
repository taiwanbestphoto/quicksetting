# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build Commands

```bash
# Build debug APK
./gradlew assembleDebug

# Build release APK
./gradlew assembleRelease

# Clean build
./gradlew clean

# Run lint
./gradlew lint
```

APK outputs to `app/build/outputs/apk/debug/` or `app/build/outputs/apk/release/`.

## Architecture

**QuickSettings** is a native Android app (minSdk 24, targetSdk 34) written in Kotlin that provides quick-access shortcuts to system settings and commonly-used actions.

### Core Components

- **MainActivity** (`MainActivity.kt`): Main screen with 30 YouTube/richlink slots, 15 LINE message slots, and 7 system setting buttons. Edit mode allows swapping positions. Long-press to edit individual items.
- **SettingsActivity** (`SettingsActivity.kt`): Secondary screen for debug log, export/import settings as JSON, and about info.
- **FlexWidgetProvider** (`widget/FlexWidgetProvider.kt`): Android home screen widget provider. Widgets are configured via `WidgetConfigActivity`. Supports LINE messages, YouTube links, location shortcuts, system settings, and color widgets.
- **DebugLog** (`DebugLog.kt`): In-app debug logging utility with file persistence.

### Data Persistence

All settings stored in `SharedPreferences` under `SettingsActivity.PREFS_NAME` ("quick_settings_prefs"):
- LINE messages: `line_msg_1` through `line_msg_15`
- YouTube richlinks: `youtube_name_N`, `youtube_id_N` (N = 1-30)
- Locations: `loc_name_N`, `loc_lat_N`, `loc_lng_N`, `loc_addr_N` (N = 1-10)
- Widget types: `widget_prefs` SharedPreferences stores `widget_type_<appWidgetId>`

### Widget System

Widgets use `FlexWidgetProvider` which stores type in `widget_prefs`. Types include:
- `line_msg_1` through `line_msg_15` - LINE message shortcuts
- `youtube_1` through `youtube_10` - YouTube/URL shortcuts
- `loc_1` through `loc_6` - Location shortcuts
- `developer`, `navigation`, `accessibility`, `backtap`, `hotspot` - System settings
- `color_white`, `color_blue`, `color_red` - Color widgets (removed)

Widget layouts: `widget_button.xml` (default), `widget_button_blue/red/white.xml`, `widget_button_loc.xml` (for locations).

### Xiaomi/HyperOS Specifics

Some intents target Xiaomi-specific components:
- BackTap settings: `com.miui.securitycore/com.miui.miinput.gesture.backtap.BackTapSettingsActivity`
- Accessibility: `com.android.settings.accessibility.MiuiAccessibilitySettingsActivity`
- Hotspot fallback: `com.miui.securitycenter` activities

### Key Files

- `SPEC.md` - Project specification document
- `app/build.gradle` - Build configuration
- `app/src/main/AndroidManifest.xml` - App manifest
- `res/xml/widget_*.xml` - Widget provider XML definitions