# Release Checklist

## Before Upload

- Set release signing config in Android Studio / CI secret store
- Verify `versionCode` and `versionName` in [app/build.gradle](../app/build.gradle)
- Run unit tests and instrumentation smoke test
- Build release bundle: `gradle :app:bundleRelease`
- Validate AAB in Play Console internal test track

## Quality Gates

- No crash on launch, pause, resume, or background/foreground transitions
- Stable frame pacing on at least one low-end and one mid-range device
- UI controls usable on phone and tablet aspect ratios
- Audio toggles respected at runtime

## Store Submission Assets

- 512x512 app icon
- Feature graphic
- 2 to 8 screenshots
- Privacy policy URL
- Short and long descriptions from [PLAY_STORE_ASSETS.md](PLAY_STORE_ASSETS.md)