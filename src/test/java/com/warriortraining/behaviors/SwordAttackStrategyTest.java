package com.warriortraining.behaviors;

import com.warriortraining.behaviors.attack.AttackStyle;
import com.warriortraining.behaviors.attack.SwordAttackStrategy;
import com.warriortraining.engine.CombatWorld;
import com.warriortraining.entities.CombatActor;
import com.warriortraining.entities.Projectile;
import com.warriortraining.entities.Team;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class SwordAttackStrategyTest {

    @Test
    void swordAttackDamagesTargetInFront() {
        DummyActor attacker = new DummyActor(Team.PLAYER, 10.0, 10.0);
        DummyActor target = new DummyActor(Team.ENEMY, 90.0, 10.0);
        FakeCombatWorld combatWorld = new FakeCombatWorld(target);

        SwordAttackStrategy.INSTANCE.performAttack(attacker, combatWorld, 1.0, 0.0);

        assertEquals(1, combatWorld.impactCount);
        assertNotNull(combatWorld.damagedTarget);
        assertEquals(AttackStyle.BLADE, combatWorld.lastStyle);
        assertEquals(target, combatWorld.damagedTarget);
    }

    private static final class FakeCombatWorld implements CombatWorld {

        private final CombatActor target;
        private CombatActor damagedTarget;
        private AttackStyle lastStyle;
        private int impactCount;

        private FakeCombatWorld(CombatActor target) {
            this.target = target;
        }

        @Override
        public CombatActor findNearestOpponentInArc(CombatActor attacker, double directionX, double directionY, double range, double halfAngleRadians) {
            return target;
        }

        @Override
        public void damageActor(Team sourceTeam, CombatActor target, double damage, double knockbackX, double knockbackY, AttackStyle style) {
            this.damagedTarget = target;
            this.lastStyle = style;
        }

        @Override
        public void spawnProjectile(Projectile projectile) {
        }

        @Override
        public void spawnImpact(double x, double y, double radius, AttackStyle style) {
            impactCount++;
            lastStyle = style;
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

        private DummyActor(Team team, double x, double y) {
            super("dummy", team, x, y, 16.0, 100.0);
        }
    }
}