# Warrior Training

Warrior Training is a polished 2D JavaFX action prototype built around the Strategy pattern. You control a battle-hardened warrior inside a stylized arena, switch instantly between sword and gun combat, alternate between run and sneak movement styles, and survive against aggressive enemy raiders.

## Project Overview

The original repository contained a minimal strategy-pattern exercise. It has been rebuilt into a production-ready game prototype with a layered architecture, a real-time game loop, AI-driven enemies, collision detection, combat feedback, HUD overlays, configurable controls, and automated tests for core behavior logic.

## Features

- Real-time JavaFX game loop with delta-time movement
- Player-controlled warrior with responsive keyboard controls
- Strategy-based combat switching between sword and gun attacks
- Strategy-based movement switching between run and sneak modes
- Enemy AI with pursuit, strafing, melee pressure, and wave scaling
- Health system, damage numbers, hit flashes, impact pulses, and screen shake
- Collision detection for melee range and projectile combat
- Layered UI with HUD, controls panel, pause screen, and game-over screen
- Canvas-based stylized character rendering and animated combat effects
- Maven build with JUnit 5 unit tests

## Visuals

The game uses hand-authored JavaFX rendering instead of external sprite packs, producing a clean prototype look with:

- Animated character silhouettes and weapon effects
- Gradient arena backdrop and tactical grid treatment
- HUD cards and menu overlays styled through CSS

To capture a screenshot locally, run the game and use your OS screenshot tooling while the arena is active.

## Controls

- `WASD` or arrow keys: move
- `Space`: attack
- `1`: equip sword
- `2`: equip gun
- `3`: switch to run movement
- `4`: switch to sneak movement
- `Enter`: start or restart run
- `Esc`: pause or resume

## Installation

### Prerequisites

- JDK 21 or newer
- Maven 3.9 or newer

### Clone And Build

```bash
mvn clean test
```

## How To Run The Game

```bash
mvn javafx:run
```

## Project Structure

```text
src/
	main/
		java/com/warriortraining/
			behaviors/   Strategy pattern implementations
			engine/      Game loop, world state, renderer, effects
			entities/    Player, enemies, projectiles, shared actor model
			input/       Configurable controls and key state tracking
			ui/          HUD, overlays, JavaFX scene composition
			config/      Runtime constants and app configuration
			utils/       Math and vector helpers
		resources/
			assets/      Placeholders for images, sprites, and audio
			styles/      Application CSS
	test/
		java/com/warriortraining/
			behaviors/   Unit tests for movement and attack strategies
			entities/    Unit tests for player behavior switching
docs/
	ARCHITECTURE.md  Architecture and design rationale
```

## Technologies Used

- Java 21
- JavaFX
- Maven
- JUnit 5

## Architecture Notes

- `GameController` coordinates input, world updates, and UI state
- `GameLoop` manages frame timing with delta clamping for stable updates
- `GameWorld` contains simulation state and combat resolution logic
- `GameRenderer` handles drawing separately from gameplay logic
- `AttackStrategy` and `MovementStrategy` implement clean runtime-swappable behaviors

## Future Improvements

- Audio and music layering
- Additional enemy archetypes and boss encounters
- Save data and progression
- Environmental hazards and destructible cover
- Options menu for runtime key rebinding

## Testing

Run the automated suite with:

```bash
mvn test
```

The tests focus on strategy behavior correctness and player equipment switching to keep the action systems stable as the game expands.

## Design Decisions

- Uses a loop-driven architecture rather than controller-heavy UI logic for deterministic frame updates
- Keeps rendering (`GameRenderer`) independent from world simulation (`GameWorld`)
- Uses Strategy pattern for attack and movement loadouts to enable runtime swapping
- Centralizes runtime constants in `config/GameConfig` to avoid magic numbers at integration points
