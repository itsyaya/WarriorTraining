package com.warriortraining.behaviors.movement;

public final class RunMovementStrategy implements MovementStrategy {

    public static final RunMovementStrategy INSTANCE = new RunMovementStrategy();

    private RunMovementStrategy() {
    }

    @Override
    public String displayName() {
        return "Run";
    }

    @Override
    public double maxSpeed() {
        return 330.0;
    }

    @Override
    public double acceleration() {
        return 11.5;
    }

    @Override
    public double dragPerSecond() {
        return 7.0;
    }

    @Override
    public double animationTempo() {
        return 7.2;
    }

    @Override
    public double awarenessMultiplier() {
        return 1.0;
    }
}