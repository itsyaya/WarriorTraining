package com.warriortraining.engine.effects;

import com.warriortraining.behaviors.attack.AttackStyle;

public final class FloatingText {

    private final String text;
    private final double startX;
    private final double startY;
    private final double totalLifetime;
    private final AttackStyle style;

    private double x;
    private double y;
    private double lifetimeRemaining;

    public FloatingText(String text, double x, double y, double lifetimeSeconds, AttackStyle style) {
        this.text = text;
        this.startX = x;
        this.startY = y;
        this.x = x;
        this.y = y;
        this.totalLifetime = lifetimeSeconds;
        this.lifetimeRemaining = lifetimeSeconds;
        this.style = style;
    }

    public void update(double deltaTime) {
        lifetimeRemaining -= deltaTime;
        y -= 42.0 * deltaTime;
    }

    public boolean isExpired() {
        return lifetimeRemaining <= 0.0;
    }

    public String getText() {
        return text;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getDriftRatio() {
        return totalLifetime <= 0.0 ? 0.0 : 1.0 - (lifetimeRemaining / totalLifetime);
    }

    public double getOpacity() {
        return totalLifetime <= 0.0 ? 0.0 : Math.max(0.0, lifetimeRemaining / totalLifetime);
    }

    public AttackStyle getStyle() {
        return style;
    }

    public double getStartX() {
        return startX;
    }

    public double getStartY() {
        return startY;
    }
}