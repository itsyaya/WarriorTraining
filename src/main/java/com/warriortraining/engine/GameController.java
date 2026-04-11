package com.warriortraining.engine;

import com.warriortraining.behaviors.attack.GunAttackStrategy;
import com.warriortraining.behaviors.attack.SwordAttackStrategy;
import com.warriortraining.behaviors.movement.RunMovementStrategy;
import com.warriortraining.behaviors.movement.SneakMovementStrategy;
import com.warriortraining.input.InputAction;
import com.warriortraining.input.InputConfig;
import com.warriortraining.input.InputState;
import com.warriortraining.ui.ControlsPane;
import com.warriortraining.ui.HudPane;
import com.warriortraining.ui.MenuOverlay;
import javafx.scene.canvas.Canvas;

public final class GameController {

    private static final double ARENA_WIDTH = 1600.0;
    private static final double ARENA_HEIGHT = 900.0;

    private final Canvas canvas;
    private final InputState inputState;
    private final HudPane hudPane;
    private final ControlsPane controlsPane;
    private final MenuOverlay menuOverlay;
    private final GameWorld gameWorld;
    private final GameRenderer gameRenderer;
    private final GameLoop gameLoop;

    private GameState gameState = GameState.MENU;

    public GameController(
        Canvas canvas,
        InputState inputState,
        InputConfig inputConfig,
        HudPane hudPane,
        ControlsPane controlsPane,
        MenuOverlay menuOverlay
    ) {
        this.canvas = canvas;
        this.inputState = inputState;
        this.hudPane = hudPane;
        this.controlsPane = controlsPane;
        this.menuOverlay = menuOverlay;
        this.gameWorld = new GameWorld(ARENA_WIDTH, ARENA_HEIGHT);
        this.gameRenderer = new GameRenderer(ARENA_WIDTH, ARENA_HEIGHT);
        this.gameLoop = new GameLoop(this::update, this::render);

        controlsPane.setControlsText(inputConfig.describeControls());
        hudPane.refresh(gameState, gameWorld);
        menuOverlay.refresh(gameState, gameWorld);
    }

    public void start() {
        gameLoop.start();
    }

    public void stop() {
        gameLoop.stop();
    }

    private void update(double deltaTime) {
        switch (gameState) {
            case MENU -> {
                if (inputState.consumePress(InputAction.START)) {
                    beginRun();
                }
            }
            case PLAYING -> {
                if (inputState.consumePress(InputAction.PAUSE)) {
                    gameState = GameState.PAUSED;
                    gameLoop.resetClock();
                } else {
                    handleStrategySwitches();
                    gameWorld.update(deltaTime, inputState);
                    if (gameWorld.isPlayerDefeated()) {
                        gameState = GameState.GAME_OVER;
                        gameLoop.resetClock();
                    }
                }
            }
            case PAUSED -> {
                if (inputState.consumePress(InputAction.PAUSE)) {
                    gameState = GameState.PLAYING;
                    gameLoop.resetClock();
                } else if (inputState.consumePress(InputAction.START)) {
                    beginRun();
                }
            }
            case GAME_OVER -> {
                if (inputState.consumePress(InputAction.START)) {
                    beginRun();
                }
            }
        }

        hudPane.refresh(gameState, gameWorld);
        menuOverlay.refresh(gameState, gameWorld);
        inputState.endFrame();
    }

    private void render() {
        gameRenderer.render(canvas.getGraphicsContext2D(), gameWorld, canvas.getWidth(), canvas.getHeight());
    }

    private void beginRun() {
        gameWorld.resetRun();
        gameState = GameState.PLAYING;
        gameLoop.resetClock();
    }

    private void handleStrategySwitches() {
        if (inputState.consumePress(InputAction.SWORD_MODE)) {
            gameWorld.getPlayer().setAttackStrategy(SwordAttackStrategy.INSTANCE);
        }
        if (inputState.consumePress(InputAction.GUN_MODE)) {
            gameWorld.getPlayer().setAttackStrategy(GunAttackStrategy.INSTANCE);
        }
        if (inputState.consumePress(InputAction.RUN_MODE)) {
            gameWorld.getPlayer().setMovementStrategy(RunMovementStrategy.INSTANCE);
        }
        if (inputState.consumePress(InputAction.SNEAK_MODE)) {
            gameWorld.getPlayer().setMovementStrategy(SneakMovementStrategy.INSTANCE);
        }
    }
}