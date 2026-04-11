package com.warriortraining.mobile.game;

public final class Vector2 {

    public float x;
    public float y;

    public Vector2() {
        this(0f, 0f);
    }

    public Vector2(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public Vector2 set(float newX, float newY) {
        x = newX;
        y = newY;
        return this;
    }

    public Vector2 add(float dx, float dy) {
        x += dx;
        y += dy;
        return this;
    }

    public float length() {
        return (float) Math.hypot(x, y);
    }

    public Vector2 normalize() {
        float len = length();
        if (len > 0.0001f) {
            x /= len;
            y /= len;
        }
        return this;
    }
}