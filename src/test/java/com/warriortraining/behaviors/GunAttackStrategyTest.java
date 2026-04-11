package com.warriortraining.behaviors;

import com.warriortraining.behaviors.attack.AttackStyle;
import com.warriortraining.behaviors.attack.GunAttackStrategy;
import com.warriortraining.engine.CombatWorld;
import com.warriortraining.entities.CombatActor;
import com.warriortraining.entities.Projectile;
import com.warriortraining.entities.Team;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class GunAttackStrategyTest {

    @Test
    void gunAttackSpawnsBallisticProjectile() {
        FakeCombatWorld combatWorld = new FakeCombatWorld();
        DummyActor attacker = new DummyActor();

        GunAttackStrategy.INSTANCE.performAttack(attacker, combatWorld, 1.0, 0.0);

        assertEquals(1, combatWorld.impactCount);
        assertNotNull(combatWorld.spawnedProjectile);
        assertEquals(AttackStyle.BALLISTIC, combatWorld.spawnedProjectile.getStyle());
        assertEquals(Team.PLAYER, combatWorld.spawnedProjectile.getTeam());
    }

    private static final class FakeCombatWorld implements CombatWorld {

        private Projectile spawnedProjectile;
        private int impactCount;

        @Override
        public CombatActor findNearestOpponentInArc(CombatActor attacker, double directionX, double directionY, double range, double halfAngleRadians) {
            return null;
        }

        @Override
        public void damageActor(Team sourceTeam, CombatActor target, double damage, double knockbackX, double knockbackY, AttackStyle style) {
        }

        @Override
        public void spawnProjectile(Projectile projectile) {
            spawnedProjectile = projectile;
        }

        @Override
        public void spawnImpact(double x, double y, double radius, AttackStyle style) {
            impactCount++;
        }

        @Override
        public double getArenaWidth() {
            return 1000.0;
        }

        @Override
        public double getArenaHeight() {
            return 1000.0;
        }

        @Override
        public double getElapsedTimeSeconds() {
            return 0.0;
        }
    }

    private static final class DummyActor extends CombatActor {

        private DummyActor() {
            super("dummy", Team.PLAYER, 0.0, 0.0, 16.0, 100.0);
        }
    }
}