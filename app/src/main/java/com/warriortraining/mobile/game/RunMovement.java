package com.warriortraining.mobile.game;

public final class RunMovement implements MovementBehavior {
    @Override
    public float maxSpeed() {
        return 480f;
    }

    @Override
    public float acceleration() {
        return 15f;
    }

    @Override
    public String name() {
        return "Run";
    }
}