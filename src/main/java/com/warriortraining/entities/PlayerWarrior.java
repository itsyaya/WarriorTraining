package com.warriortraining.entities;

import com.warriortraining.behaviors.attack.AttackStrategy;
import com.warriortraining.behaviors.movement.MovementStrategy;
import com.warriortraining.engine.CombatWorld;
import com.warriortraining.input.InputAction;
import com.warriortraining.input.InputState;

public final class PlayerWarrior extends CombatActor {

    private AttackStrategy attackStrategy;
    private MovementStrategy movementStrategy;

    public PlayerWarrior(double startX, double startY, AttackStrategy attackStrategy, MovementStrategy movementStrategy) {
        super("Vanguard", Team.PLAYER, startX, startY, 28.0, 140.0);
        this.attackStrategy = attackStrategy;
        this.movementStrategy = movementStrategy;
    }

    public AttackStrategy getAttackStrategy() {
        return attackStrategy;
    }

    public MovementStrategy getMovementStrategy() {
        return movementStrategy;
    }

    public void setAttackStrategy(AttackStrategy attackStrategy) {
        if (attackStrategy != null) {
            this.attackStrategy = attackStrategy;
        }
    }

    public void setMovementStrategy(MovementStrategy movementStrategy) {
        if (movementStrategy != null) {
            this.movementStrategy = movementStrategy;
        }
    }

    public void update(double deltaTime, InputState inputState, CombatWorld world) {
        tick(deltaTime);

        double movementX = inputState.movementX();
        double movementY = inputState.movementY();
        movementStrategy.applyMovement(this, movementX, movementY, deltaTime);

        if (Math.hypot(movementX, movementY) > 0.0001) {
            setFacing(movementX, movementY);
        } else if (getSpeed() > 6.0) {
            setFacing(velocity().getX(), velocity().getY());
        }

        if (inputState.isActive(InputAction.ATTACK) && canAttack()) {
            attackStrategy.performAttack(this, world, getFacingX(), getFacingY());
            triggerAttack(attackStrategy.cooldownSeconds(), attackStrategy.attackAnimationSeconds());
        }

        integrate(deltaTime);
        clampToArena(world.getArenaWidth(), world.getArenaHeight());
    }
}