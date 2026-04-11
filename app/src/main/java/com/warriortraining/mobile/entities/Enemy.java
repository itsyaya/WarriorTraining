package com.warriortraining.mobile.entities;

import com.warriortraining.mobile.game.Vector2;

public final class Enemy {
    public final Vector2 position = new Vector2();
    public final Vector2 velocity = new Vector2();
    public float health = 70f;
    public float speed = 210f;

    public Enemy(float x, float y) {
        position.set(x, y);
    }

    public boolean isAlive() {
        return health > 0f;
    }
}