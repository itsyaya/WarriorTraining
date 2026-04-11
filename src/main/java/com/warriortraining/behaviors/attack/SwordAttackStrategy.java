package com.warriortraining.behaviors.attack;

import com.warriortraining.engine.CombatWorld;
import com.warriortraining.entities.CombatActor;

public final class SwordAttackStrategy implements AttackStrategy {

    public static final SwordAttackStrategy INSTANCE = new SwordAttackStrategy();

    private static final double DAMAGE = 34.0;
    private static final double RANGE = 128.0;
    private static final double HALF_ANGLE = 0.82;
    private static final double KNOCKBACK = 280.0;

    private SwordAttackStrategy() {
    }

    @Override
    public String displayName() {
        return "Sword";
    }

    @Override
    public double cooldownSeconds() {
        return 0.42;
    }

    @Override
    public double attackAnimationSeconds() {
        return 0.18;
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
        double impactX = attacker.getX() + normalizedX * (attacker.getRadius() + 18.0);
        double impactY = attacker.getY() + normalizedY * (attacker.getRadius() + 18.0);

        world.spawnImpact(impactX, impactY, 44.0, AttackStyle.BLADE);
        CombatActor target = world.findNearestOpponentInArc(attacker, normalizedX, normalizedY, RANGE, HALF_ANGLE);
        if (target != null) {
            world.damageActor(
                attacker.getTeam(),
                target,
                DAMAGE,
                normalizedX * KNOCKBACK,
                normalizedY * KNOCKBACK,
                AttackStyle.BLADE
            );
        }
    }
}