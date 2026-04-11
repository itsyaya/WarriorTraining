package com.warriortraining.utils;

public final class Vector2 {

    private double x;
    private double y;

    public Vector2() {
        this(0.0, 0.0);
    }

    public Vector2(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public Vector2 set(double newX, double newY) {
        x = newX;
        y = newY;
        return this;
    }

    public Vector2 set(Vector2 other) {
        return set(other.x, other.y);
    }

    public Vector2 add(double deltaX, double deltaY) {
        x += deltaX;
        y += deltaY;
        return this;
    }

    public Vector2 addScaled(Vector2 other, double scale) {
        x += other.x * scale;
        y += other.y * scale;
        return this;
    }

    public Vector2 scale(double factor) {
        x *= factor;
        y *= factor;
        return this;
    }

    public double length() {
        return Math.hypot(x, y);
    }

    public double lengthSquared() {
        return x * x + y * y;
    }

    public Vector2 normalize() {
        double length = length();
        if (length > 0.0001) {
            x /= length;
            y /= length;
        }
        return this;
    }

    public Vector2 clampLength(double maxLength) {
        double lengthSquared = lengthSquared();
        double maxSquared = maxLength * maxLength;
        if (lengthSquared > maxSquared && lengthSquared > 0.0) {
            double factor = maxLength / Math.sqrt(lengthSquared);
            scale(factor);
        }
        return this;
    }

    public double dot(double otherX, double otherY) {
        return x * otherX + y * otherY;
    }
}