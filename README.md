# Claim holder check (Android)

Confirms the person filing an insurance claim is the policy holder. I put this together in Kotlin for Android.

The claimant takes a selfie at submission and we match it to the policy photo on file.

The matching runs in the FaceOnLive SDK, so the images stay on your own device or server.

## How to run it

1. Open the folder in Android Studio. There is no project file in here, so create an empty Android app and copy `app/` over.
2. Put `facerecognitionsdk.aar` in `libs/`. The release page has it.
3. Replace the license placeholder in `Check.kt` and run on a real arm64 phone. Emulators are no good for liveness.

## Files

- `app/build.gradle`
- `app/src/main/java/com/example/check/Check.kt`

## Things to know

Use `FaceEngine.worker` or your own thread for every engine call. Calling it on the UI thread will freeze the screen.

Thanks for reading. Pull requests with small fixes are fine.
