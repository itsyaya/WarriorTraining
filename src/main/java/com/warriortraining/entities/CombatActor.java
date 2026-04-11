package com.warriortraining.entities;

import com.warriortraining.utils.MathUtil;
import com.warriortraining.utils.Vector2;

public abstract class CombatActor {

    private final String displayName;
    private final Team team;
    private final double radius;
    private final double maxHealth;
    private final Vector2 position;
    private final Vector2 velocity;

    private double health;
    private double facingX = 1.0;
    private double facingY = 0.0;
    private double attackCooldownRemaining;
    private double attackAnimationRemaining;
    private double hitFlashRemaining;
    private double strideTime;

    protected CombatActor(String displayName, Team team, double startX, double startY, double radius, double maxHealth) {
        this.displayName = displayName;
        this.team = team;
        this.radius = radius;
        this.maxHealth = maxHealth;
        this.health = maxHealth;
        this.position = new Vector2(startX, startY);
        this.velocity = new Vector2();
    }

    public String getDisplayName() {
        return displayName;
    }

    public Team getTeam() {
        return team;
    }

    public double getRadius() {
        return radius;
    }

    public double getMaxHealth() {
        return maxHealth;
    }

    public double getHealth() {
        return health;
    }

    public double getHealthRatio() {
        return maxHealth <= 0.0 ? 0.0 : health / maxHealth;
    }

    public Vector2 position() {
        return position;
    }

    public Vector2 velocity() {
        return velocity;
    }

    public double getX() {
        return position.getX();
    }

    public double getY() {
        return position.getY();
    }

    public double getFacingX() {
        return facingX;
    }

    public double getFacingY() {
        return facingY;
    }

    public double getAttackAnimationRemaining() {
        return attackAnimationRemaining;
    }

    public double getHitFlashRemaining() {
        return hitFlashRemaining;
    }

    public double getStrideTime() {
        return strideTime;
    }

    public double getSpeed() {
        return velocity.length();
    }

    public boolean isAlive() {
        return health > 0.0;
    }

    public boolean canAttack() {
        return attackCooldownRemaining <= 0.0;
    }

    public void setFacing(double directionX, double directionY) {
        double length = Math.hypot(directionX, directionY);
        if (length > 0.0001) {
            facingX = directionX / length;
            facingY = directionY / length;
        }
    }

    public void tick(double deltaTime) {
        attackCooldownRemaining = Math.max(0.0, attackCooldownRemaining - deltaTime);
        attackAnimationRemaining = Math.max(0.0, attackAnimationRemaining - deltaTime);
        hitFlashRemaining = Math.max(0.0, hitFlashRemaining - deltaTime);
        strideTime += getSpeed() * deltaTime * 0.04;
    }

    public void triggerAttack(double cooldownSeconds, double animationSeconds) {
        attackCooldownRemaining = cooldownSeconds;
        attackAnimationRemaining = animationSeconds;
    }

    public void setHitFlash(double durationSeconds) {
        hitFlashRemaining = Math.max(hitFlashRemaining, durationSeconds);
    }

    public double applyDamage(double amount) {
        double before = health;
        health = MathUtil.clamp(health - amount, 0.0, maxHealth);
        return before - health;
    }

    public void integrate(double deltaTime) {
        position.addScaled(velocity, deltaTime);
    }

    public void clampToArena(double width, double height) {
        position.set(
            MathUtil.clamp(position.getX(), radius, width - radius),
            MathUtil.clamp(position.getY(), radius, height - radius)
        );
    }
}