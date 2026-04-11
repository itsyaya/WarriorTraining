package com.warriortraining.input;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javafx.scene.input.KeyCode;

public final class InputConfig {

    private final Map<InputAction, List<KeyCode>> bindings;
    private final Map<KeyCode, List<InputAction>> reverseLookup;

    public InputConfig(Map<InputAction, List<KeyCode>> bindings) {
        this.bindings = new EnumMap<>(InputAction.class);
        this.reverseLookup = new EnumMap<>(KeyCode.class);

        for (InputAction action : InputAction.values()) {
            List<KeyCode> actionBindings = new ArrayList<>(bindings.getOrDefault(action, List.of()));
            this.bindings.put(action, List.copyOf(actionBindings));
            for (KeyCode keyCode : actionBindings) {
                reverseLookup.computeIfAbsent(keyCode, ignored -> new ArrayList<>()).add(action);
            }
        }
    }

    public static InputConfig defaultConfig() {
        Map<InputAction, List<KeyCode>> defaults = new EnumMap<>(InputAction.class);
        defaults.put(InputAction.MOVE_UP, List.of(KeyCode.W, KeyCode.UP));
        defaults.put(InputAction.MOVE_DOWN, List.of(KeyCode.S, KeyCode.DOWN));
        defaults.put(InputAction.MOVE_LEFT, List.of(KeyCode.A, KeyCode.LEFT));
        defaults.put(InputAction.MOVE_RIGHT, List.of(KeyCode.D, KeyCode.RIGHT));
        defaults.put(InputAction.ATTACK, List.of(KeyCode.SPACE));
        defaults.put(InputAction.SWORD_MODE, List.of(KeyCode.DIGIT1));
        defaults.put(InputAction.GUN_MODE, List.of(KeyCode.DIGIT2));
        defaults.put(InputAction.RUN_MODE, List.of(KeyCode.DIGIT3));
        defaults.put(InputAction.SNEAK_MODE, List.of(KeyCode.DIGIT4));
        defaults.put(InputAction.START, List.of(KeyCode.ENTER));
        defaults.put(InputAction.PAUSE, List.of(KeyCode.ESCAPE));
        return new InputConfig(defaults);
    }

    public List<InputAction> actionsFor(KeyCode keyCode) {
        return reverseLookup.getOrDefault(keyCode, Collections.emptyList());
    }

    public String describeControls() {
        return String.join(
            System.lineSeparator(),
            "Move   W A S D or Arrow Keys",
            "Attack Space",
            "Sword  1",
            "Gun    2",
            "Run    3",
            "Sneak  4",
            "Start  Enter",
            "Pause  Esc"
        );
    }

    public Set<InputAction> actions() {
        return bindings.keySet();
    }
}