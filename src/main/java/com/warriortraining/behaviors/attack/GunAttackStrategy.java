package com.warriortraining.behaviors.attack;

import com.warriortraining.engine.CombatWorld;
import com.warriortraining.entities.CombatActor;
import com.warriortraining.entities.Projectile;

public final class GunAttackStrategy implements AttackStrategy {

    public static final GunAttackStrategy INSTANCE = new GunAttackStrategy();

    private static final double PROJECTILE_SPEED = 840.0;
    private static final double DAMAGE = 18.0;
    private static final double RANGE = 760.0;

    private GunAttackStrategy() {
    }

    @Override
    public String displayName() {
        return "Gun";
    }

    @Override
    public double cooldownSeconds() {
        return 0.24;
    }

    @Override
    public double attackAnimationSeconds() {
        return 0.12;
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
        double startX = attacker.getX() + normalizedX * (attacker.getRadius() + 14.0);
        double startY = attacker.getY() + normalizedY * (attacker.getRadius() + 14.0);

        world.spawnImpact(startX, startY, 30.0, AttackStyle.BALLISTIC);
        world.spawnProjectile(new Projectile(
            startX,
            startY,
            normalizedX * PROJECTILE_SPEED,
            normalizedY * PROJECTILE_SPEED,
            DAMAGE,
            6.0,
            RANGE / PROJECTILE_SPEED,
            attacker.getTeam(),
            AttackStyle.BALLISTIC
        ));
    }
}