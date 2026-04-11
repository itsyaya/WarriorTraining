package com.warriortraining.behaviors.movement;

public final class SneakMovementStrategy implements MovementStrategy {

    public static final SneakMovementStrategy INSTANCE = new SneakMovementStrategy();

    private SneakMovementStrategy() {
    }

    @Override
    public String displayName() {
        return "Sneak";
    }

    @Override
    public double maxSpeed() {
        return 180.0;
    }

    @Override
    public double acceleration() {
        return 9.0;
    }

    @Override
    public double dragPerSecond() {
        return 10.0;
    }

    @Override
    public double animationTempo() {
        return 4.0;
    }

    @Override
    public double awarenessMultiplier() {
        return 0.62;
    }
}