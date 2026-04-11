# Warrior Training Android

Warrior Training is now a native Android action game prototype built for Play Store delivery. The app uses a SurfaceView render loop, touch controls, runtime-swappable strategy behaviors for movement and attack, lightweight persistence, and release-ready Android packaging settings.

## Features

- Native Android app module with modern Gradle + AndroidX setup
- 60 FPS target game loop with delta-time updates
- Touch joystick movement and combat buttons
- Runtime behavior swapping:
	- Attack: Sword or Gun
	- Movement: Run or Sneak
- Enemy spawning, collision detection, health, and score
- Start menu, pause dialog, and settings screen
- SharedPreferences persistence for best score and audio toggles
- Audio lifecycle handling on pause/resume
- Adaptive icon and splash theme
- Release build configured with R8 + resource shrinking

## Mobile Controls

- Left virtual joystick: move player
- ATK button: attack continuously while pressed
- WPN button: switch sword/gun
- MOV button: switch run/sneak
- Top-right pause button: open pause menu

## Architecture Overview

- Game loop and rendering:
	- [GameSurfaceView.java](app/src/main/java/com/warriortraining/mobile/game/GameSurfaceView.java)
	- [GameWorld.java](app/src/main/java/com/warriortraining/mobile/game/GameWorld.java)
	- [GameRenderer.java](app/src/main/java/com/warriortraining/mobile/game/GameRenderer.java)
- Strategy pattern:
	- [AttackBehavior.java](app/src/main/java/com/warriortraining/mobile/game/AttackBehavior.java)
	- [MovementBehavior.java](app/src/main/java/com/warriortraining/mobile/game/MovementBehavior.java)
	- [GunAttack.java](app/src/main/java/com/warriortraining/mobile/game/GunAttack.java)
	- [SwordAttack.java](app/src/main/java/com/warriortraining/mobile/game/SwordAttack.java)
	- [RunMovement.java](app/src/main/java/com/warriortraining/mobile/game/RunMovement.java)
	- [SneakMovement.java](app/src/main/java/com/warriortraining/mobile/game/SneakMovement.java)
- UI flow:
	- [MainMenuActivity.java](app/src/main/java/com/warriortraining/mobile/ui/MainMenuActivity.java)
	- [GameActivity.java](app/src/main/java/com/warriortraining/mobile/ui/GameActivity.java)
	- [SettingsActivity.java](app/src/main/java/com/warriortraining/mobile/ui/SettingsActivity.java)
- Persistence and audio:
	- [GamePreferences.java](app/src/main/java/com/warriortraining/mobile/persistence/GamePreferences.java)
	- [GameAudioEngine.java](app/src/main/java/com/warriortraining/mobile/audio/GameAudioEngine.java)

## Project Structure

```text
app/
	src/main/java/com/warriortraining/mobile/
		audio/
		config/
		entities/
		game/
		input/
		persistence/
		ui/
	src/main/res/
		layout/
		drawable/
		mipmap-anydpi-v26/
		values/
		xml/
	src/main/assets/
	src/test/java/
	src/androidTest/java/
```

## Build And Run

Prerequisites:

- Android Studio Jellyfish+ or newer
- Android SDK Platform 35
- JDK 17

Run locally:

1. Open project in Android Studio.
2. Sync Gradle.
3. Run app on emulator or device (API 26+).

CLI build commands:

```bash
gradle :app:assembleDebug
gradle :app:bundleRelease
```

The release AAB is generated at:

```text
app/build/outputs/bundle/release/app-release.aab
```

## Play Store Readiness

- Target SDK 35 and min SDK 26 in [app/build.gradle](app/build.gradle)
- Adaptive launcher icon in [ic_launcher.xml](app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml)
- Splash theme in [themes.xml](app/src/main/res/values/themes.xml)
- Backup and app data config in [backup_rules.xml](app/src/main/res/xml/backup_rules.xml)
- Release minification and shrinker enabled in [app/build.gradle](app/build.gradle)

## Suggested Next Production Steps

- Replace prototype generated tones with authored sound/music files
- Add privacy policy URL in Play Console listing
- Add Firebase Crashlytics and Android Vitals monitoring
- Add automated screenshot and device matrix test pipeline
