# Golden 27

<p align="center">
  <img src="assets/apple-logo.svg" alt="Golden 27 Apple-style logo" width="160">
</p>

**Golden 27** is a Chromebook-focused customizable shelf companion app.

> Important: Android apps cannot replace or control the built-in ChromeOS system shelf. Golden 27 currently runs as its own Android app.

## Latest release

Download the latest APK from the repository's **Releases** page:

https://github.com/Gavinonyt/customizable-Chromebook-shelf-that-s-copied-from-golden-gate-27/releases

The release includes:
- Golden 27 Android APK
- This README
- Golden 27 Apple-style logo (SVG)

## Install

1. Download the APK asset from the latest release.
2. Open the downloaded APK on your Android device or supported Chromebook.
3. If ChromeOS/Android asks, allow installation from the source you used.
4. Follow the install prompt.

The release APK is signed with the Android debug signing key for test distribution. It is installable, but it is not a Play Store production-signed build. Keep the same signing identity for future updates if you want Android to install them over this version.

## Build from source

1. Open the **Actions** tab.
2. Select **Build and Release Golden 27 APK**.
3. Choose **Run workflow**.
4. Enter a release version such as `1.0.0`.
5. When the workflow completes, open **Releases** to get the APK and accompanying files.

The workflow extracts `Golden-27-Android-App.zip`, applies the Apple-style launcher icon, builds the signed release variant, and publishes the APK and release documentation.

## Current prototype features

- Starts with an empty shelf.
- Adds apps installed on the device using their launcher icons.
- Tap an app icon to launch it; long-press to remove it.
- Customize icon size, shelf transparency, and shelf position.
- Saves preferences on the device.

## Project status

This is the first installable Android release of the prototype. The shelf appearance and customization options are still being developed toward the Golden Gate 27 reference. It does not modify ChromeOS system components.
