package com.warriortraining.behaviors.movement;

import com.warriortraining.entities.CombatActor;

public interface MovementStrategy {

    String displayName();

    double maxSpeed();

    double acceleration();

    double dragPerSecond();

    double animationTempo();

    double awarenessMultiplier();

    default void applyMovement(CombatActor actor, double directionX, double directionY, double deltaTime) {
        double inputLength = Math.hypot(directionX, directionY);
        double normalizedX = inputLength > 0.0001 ? directionX / inputLength : 0.0;
        double normalizedY = inputLength > 0.0001 ? directionY / inputLength : 0.0;
        double targetVelocityX = normalizedX * maxSpeed();
        double targetVelocityY = normalizedY * maxSpeed();
        double blend = Math.min(1.0, acceleration() * deltaTime);

        actor.velocity().add(
            (targetVelocityX - actor.velocity().getX()) * blend,
            (targetVelocityY - actor.velocity().getY()) * blend
        );

        if (inputLength <= 0.0001) {
            actor.velocity().scale(Math.max(0.0, 1.0 - dragPerSecond() * deltaTime));
        } else {
            actor.velocity().clampLength(maxSpeed());
        }
    }
}