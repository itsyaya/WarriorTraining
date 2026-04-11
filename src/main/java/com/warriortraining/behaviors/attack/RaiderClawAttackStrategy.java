package com.warriortraining.behaviors.attack;

import com.warriortraining.engine.CombatWorld;
import com.warriortraining.entities.CombatActor;

public final class RaiderClawAttackStrategy implements AttackStrategy {

    public static final RaiderClawAttackStrategy INSTANCE = new RaiderClawAttackStrategy();

    private static final double DAMAGE = 16.0;
    private static final double RANGE = 92.0;
    private static final double HALF_ANGLE = 0.95;
    private static final double KNOCKBACK = 180.0;

    private RaiderClawAttackStrategy() {
    }

    @Override
    public String displayName() {
        return "Claws";
    }

    @Override
    public double cooldownSeconds() {
        return 0.85;
    }

    @Override
    public double attackAnimationSeconds() {
        return 0.2;
    }

    @Override
    public double effectiveRange() {
        return RANGE;
    }

    @Override
    public void performAttack(CombatActor attacker, CombatWorld world, double directionX, double directionY) {
        double length = Math.hypot(directionX, directionY);
        double normalizedX = length > 0.0001 ? directionX / length : attacker.getFacingX();
        double normalizedY = length > 0.0001 ? directionY / length : attacker.getFacingY();

        world.spawnImpact(attacker.getX() + normalizedX * 22.0, attacker.getY() + normalizedY * 22.0, 28.0, AttackStyle.ENEMY_STRIKE);
        CombatActor target = world.findNearestOpponentInArc(attacker, normalizedX, normalizedY, RANGE, HALF_ANGLE);
        if (target != null) {
            world.damageActor(
                attacker.getTeam(),
                target,
                DAMAGE,
                normalizedX * KNOCKBACK,
                normalizedY * KNOCKBACK,
                AttackStyle.ENEMY_STRIKE
            );
        }
    }
}