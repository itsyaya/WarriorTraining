package com.warriortraining.engine;

import com.warriortraining.behaviors.attack.AttackStyle;
import com.warriortraining.entities.CombatActor;
import com.warriortraining.entities.Projectile;
import com.warriortraining.entities.Team;

public interface CombatWorld {

    CombatActor findNearestOpponentInArc(
        CombatActor attacker,
        double directionX,
        double directionY,
        double range,
        double halfAngleRadians
    );

    void damageActor(Team sourceTeam, CombatActor target, double damage, double knockbackX, double knockbackY, AttackStyle style);

    void spawnProjectile(Projectile projectile);

    void spawnImpact(double x, double y, double radius, AttackStyle style);

    double getArenaWidth();

    double getArenaHeight();

    double getElapsedTimeSeconds();
}