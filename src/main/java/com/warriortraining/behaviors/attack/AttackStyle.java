package com.warriortraining.behaviors.attack;

public enum AttackStyle {
    BLADE(6.0),
    BALLISTIC(9.0),
    ENEMY_STRIKE(5.0);

    private final double shakeMagnitude;

    AttackStyle(double shakeMagnitude) {
        this.shakeMagnitude = shakeMagnitude;
    }

    public double shakeMagnitude() {
        return shakeMagnitude;
    }
}