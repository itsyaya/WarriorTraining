package com.warriortraining.mobile.game;

public final class SneakMovement implements MovementBehavior {
    @Override
    public float maxSpeed() {
        return 250f;
    }

    @Override
    public float acceleration() {
        return 11f;
    }

    @Override
    public String name() {
        return "Sneak";
    }
}