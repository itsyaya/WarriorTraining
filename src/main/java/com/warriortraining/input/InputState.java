package com.warriortraining.input;

import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import javafx.scene.input.KeyCode;

public final class InputState {

    private final InputConfig config;
    private final Map<InputAction, Boolean> activeStates;
    private final EnumSet<InputAction> pressedThisFrame;

    public InputState(InputConfig config) {
        this.config = config;
        this.activeStates = new EnumMap<>(InputAction.class);
        this.pressedThisFrame = EnumSet.noneOf(InputAction.class);
        for (InputAction action : config.actions()) {
            activeStates.put(action, false);
        }
    }

    public void handlePressed(KeyCode keyCode) {
        for (InputAction action : config.actionsFor(keyCode)) {
            if (!activeStates.getOrDefault(action, false)) {
                pressedThisFrame.add(action);
            }
            activeStates.put(action, true);
        }
    }

    public void handleReleased(KeyCode keyCode) {
        for (InputAction action : config.actionsFor(keyCode)) {
            activeStates.put(action, false);
        }
    }

    public boolean isActive(InputAction action) {
        return activeStates.getOrDefault(action, false);
    }

    public boolean consumePress(InputAction action) {
        return pressedThisFrame.remove(action);
    }

    public double movementX() {
        double left = isActive(InputAction.MOVE_LEFT) ? 1.0 : 0.0;
        double right = isActive(InputAction.MOVE_RIGHT) ? 1.0 : 0.0;
        return right - left;
    }

    public double movementY() {
        double up = isActive(InputAction.MOVE_UP) ? 1.0 : 0.0;
        double down = isActive(InputAction.MOVE_DOWN) ? 1.0 : 0.0;
        return down - up;
    }

    public void endFrame() {
        pressedThisFrame.clear();
    }
}