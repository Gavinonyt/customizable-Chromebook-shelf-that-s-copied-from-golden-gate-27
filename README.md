# Golden 27

A Chromebook-focused customizable shelf project. The Android prototype runs as its own app; it does not replace or control the ChromeOS system shelf.

## Build the Android test APK

1. Open the **Actions** tab in this repository.
2. Select **Build Golden 27 Android APK**.
3. Choose **Run workflow** on the `main` branch.
4. Open the completed workflow run.
5. Under **Artifacts**, download `Golden-27-debug-apk`.
6. Extract the artifact ZIP to get the debug APK.

The workflow extracts `Golden-27-Android-App.zip`, finds the Gradle project inside it, runs `assembleDebug`, and uploads the APK as an artifact.

## Current prototype features

- Starts with an empty shelf.
- Adds apps installed on the device using their launcher icons.
- Tap an app icon to launch it; long-press to remove it.
- Customize icon size, shelf transparency, and shelf position.
- Saves preferences on the device.

## Notes

- This is an Android app prototype, not a ChromeOS system-shelf replacement.
- The workflow builds a debug APK for testing; it is not a Play Store release build.
- The visual design is an initial prototype and still needs refinement against the Golden Gate 27 reference.
