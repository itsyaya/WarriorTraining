package com.warriortraining.behaviors.attack;

import com.warriortraining.engine.CombatWorld;
import com.warriortraining.entities.CombatActor;

public interface AttackStrategy {

    String displayName();

    double cooldownSeconds();

    double attackAnimationSeconds();

    double effectiveRange();

    void performAttack(CombatActor attacker, CombatWorld world, double directionX, double directionY);
}