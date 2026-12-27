# Starter Android App

A minimal Java Android app with a test button, unit test, emulator UI test, and GitHub Actions APK build.

## Upload to GitHub
1. Create an empty GitHub repository.
2. Extract this ZIP, then upload the **contents** of the `StarterAndroidApp` folder to the repository root (including the hidden `.github` folder). Alternatively, use Git to commit the extracted folder's contents.
3. Open the repository's **Actions** tab and select **Build and Test Android APK**, then **Run workflow**. A push also starts the workflow.
4. Open the completed **build** job's workflow run and download `StarterAndroidApp-debug-APK` under Artifacts. Unzip it to find the APK.

## What it does
- Shows a welcome message and a button that changes the message.
- `build` job runs a simple JUnit test and builds a debug APK.
- `emulator-test` job starts an Android emulator and checks that tapping the button changes the message.
- Debug APK is for testing only, not Play Store publication.

## Customize
- UI and button logic: `app/src/main/java/com/example/starterapp/MainActivity.java`
- Display name: `app/src/main/AndroidManifest.xml`
- App ID, min/target SDK: `app/build.gradle`
- Automated builds/tests: `.github/workflows/android.yml`

## Notes
- Uses Gradle 8.11.1 via GitHub Actions, so no Gradle wrapper JAR is needed for the cloud workflow. For local builds, install Gradle 8.11.1 or generate a Gradle wrapper.
- Requires Android SDK and internet access during the GitHub build.
- This starter is not a finished custom app. It has not been compiled in this environment; the GitHub workflow is the build verification.
