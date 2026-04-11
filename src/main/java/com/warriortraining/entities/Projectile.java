package com.warriortraining.entities;

import com.warriortraining.behaviors.attack.AttackStyle;
import com.warriortraining.utils.Vector2;

public final class Projectile {

    private final Vector2 position;
    private final Vector2 velocity;
    private final Team team;
    private final AttackStyle style;
    private final double damage;
    private final double radius;
    private double lifetimeRemaining;

    public Projectile(
        double startX,
        double startY,
        double velocityX,
        double velocityY,
        double damage,
        double radius,
        double lifetimeSeconds,
        Team team,
        AttackStyle style
    ) {
        this.position = new Vector2(startX, startY);
        this.velocity = new Vector2(velocityX, velocityY);
        this.damage = damage;
        this.radius = radius;
        this.lifetimeRemaining = lifetimeSeconds;
        this.team = team;
        this.style = style;
    }

    public void update(double deltaTime) {
        position.addScaled(velocity, deltaTime);
        lifetimeRemaining -= deltaTime;
    }

    public boolean isExpired() {
        return lifetimeRemaining <= 0.0;
    }

    public double getX() {
        return position.getX();
    }

    public double getY() {
        return position.getY();
    }

    public double getVelocityX() {
        return velocity.getX();
    }

    public double getVelocityY() {
        return velocity.getY();
    }

    public double getDamage() {
        return damage;
    }

    public double getRadius() {
        return radius;
    }

    public Team getTeam() {
        return team;
    }

    public AttackStyle getStyle() {
        return style;
    }
}