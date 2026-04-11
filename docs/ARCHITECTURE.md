# Warrior Training Architecture

## Overview

Warrior Training follows a layered game architecture focused on clean separation of simulation, presentation, and interaction.

## Layers

- `engine`: frame loop, world simulation, combat orchestration, rendering
- `entities`: player, enemies, projectiles, and shared combat actor abstractions
- `behaviors.attack`: runtime-swappable attack strategies
- `behaviors.movement`: runtime-swappable movement strategies
- `input`: configurable key mappings and input state model
- `ui`: HUD, controls panel, overlay screens, and scene composition
- `config`: static application and arena constants
- `utils`: reusable math and vector helpers

## Strategy Pattern

The player delegates combat and movement to interfaces:

- `AttackStrategy`
- `MovementStrategy`

Concrete strategies such as `SwordAttackStrategy`, `GunAttackStrategy`, `RunMovementStrategy`, and `SneakMovementStrategy` can be swapped at runtime without changing entity code.

## Runtime Flow

1. `WarriorTrainingApp` boots JavaFX and creates `GameView`
2. `GameView` wires input, UI panes, canvas, and `GameController`
3. `GameController` drives `GameLoop` update and render steps
4. `GameWorld` updates simulation with delta-time and resolves combat/collisions
5. `GameRenderer` draws world state onto canvas

## Build And Quality

- Build tool: Maven
- Test framework: JUnit 5
- Commands:
  - `mvn test`
  - `mvn javafx:run`