package com.warriortraining.mobile.entities;

import com.warriortraining.mobile.game.Vector2;

public final class Projectile {
    public final Vector2 position = new Vector2();
    public final Vector2 velocity = new Vector2();
    public float damage;
    public float lifetime;

    public Projectile(float x, float y, float vx, float vy, float damage, float lifetime) {
        this.position.set(x, y);
        this.velocity.set(vx, vy);
        this.damage = damage;
        this.lifetime = lifetime;
    }
}