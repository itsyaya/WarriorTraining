package com.warriortraining.engine.effects;

import com.warriortraining.behaviors.attack.AttackStyle;

public final class ImpactPulse {

    private final double x;
    private final double y;
    private final double baseRadius;
    private final double totalLifetime;
    private final AttackStyle style;

    private double lifetimeRemaining;

    public ImpactPulse(double x, double y, double baseRadius, double lifetimeSeconds, AttackStyle style) {
        this.x = x;
        this.y = y;
        this.baseRadius = baseRadius;
        this.totalLifetime = lifetimeSeconds;
        this.lifetimeRemaining = lifetimeSeconds;
        this.style = style;
    }

    public void update(double deltaTime) {
        lifetimeRemaining -= deltaTime;
    }

    public boolean isExpired() {
        return lifetimeRemaining <= 0.0;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getBaseRadius() {
        return baseRadius;
    }

    public double getLifeRatio() {
        return totalLifetime <= 0.0 ? 0.0 : lifetimeRemaining / totalLifetime;
    }

    public AttackStyle getStyle() {
        return style;
    }
}