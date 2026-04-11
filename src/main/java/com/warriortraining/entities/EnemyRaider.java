package com.warriortraining.entities;

import com.warriortraining.behaviors.attack.AttackStrategy;
import com.warriortraining.behaviors.attack.RaiderClawAttackStrategy;
import com.warriortraining.behaviors.movement.MovementStrategy;
import com.warriortraining.behaviors.movement.RunMovementStrategy;
import com.warriortraining.engine.CombatWorld;

public final class EnemyRaider extends CombatActor {

    private final MovementStrategy movementStrategy;
    private final AttackStrategy attackStrategy;
    private final double strafeSeed;

    public EnemyRaider(double startX, double startY, double maxHealth, double strafeSeed) {
        super("Raider", Team.ENEMY, startX, startY, 24.0, maxHealth);
        this.movementStrategy = RunMovementStrategy.INSTANCE;
        this.attackStrategy = RaiderClawAttackStrategy.INSTANCE;
        this.strafeSeed = strafeSeed;
    }

    public MovementStrategy getMovementStrategy() {
        return movementStrategy;
    }

    public AttackStrategy getAttackStrategy() {
        return attackStrategy;
    }

    public void update(double deltaTime, CombatWorld world, PlayerWarrior player) {
        tick(deltaTime);

        if (!player.isAlive()) {
            movementStrategy.applyMovement(this, 0.0, 0.0, deltaTime);
            integrate(deltaTime);
            clampToArena(world.getArenaWidth(), world.getArenaHeight());
            return;
        }

        double toPlayerX = player.getX() - getX();
        double toPlayerY = player.getY() - getY();
        double distance = Math.hypot(toPlayerX, toPlayerY);
        double normalizedX = distance > 0.0001 ? toPlayerX / distance : 0.0;
        double normalizedY = distance > 0.0001 ? toPlayerY / distance : 0.0;
        double detectionRadius = 480.0 * player.getMovementStrategy().awarenessMultiplier() + 120.0;

        if (distance <= detectionRadius) {
            setFacing(normalizedX, normalizedY);
            double preferredDistance = 98.0 + player.getRadius();
            double perpendicularX = -normalizedY;
            double perpendicularY = normalizedX;
            double strafeWeight = Math.sin(world.getElapsedTimeSeconds() * 1.7 + strafeSeed) * 0.55;
            double moveX = perpendicularX * strafeWeight;
            double moveY = perpendicularY * strafeWeight;

            if (distance > preferredDistance + 24.0) {
                moveX += normalizedX;
                moveY += normalizedY;
            } else if (distance < preferredDistance * 0.72) {
                moveX -= normalizedX * 0.8;
                moveY -= normalizedY * 0.8;
            }

            movementStrategy.applyMovement(this, moveX, moveY, deltaTime);

            if (distance <= attackStrategy.effectiveRange() + player.getRadius() && canAttack()) {
                attackStrategy.performAttack(this, world, normalizedX, normalizedY);
                triggerAttack(attackStrategy.cooldownSeconds(), attackStrategy.attackAnimationSeconds());
            }
        } else {
            movementStrategy.applyMovement(this, 0.0, 0.0, deltaTime);
        }

        integrate(deltaTime);
        clampToArena(world.getArenaWidth(), world.getArenaHeight());
    }
}