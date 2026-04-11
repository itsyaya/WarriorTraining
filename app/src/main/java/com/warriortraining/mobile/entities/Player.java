package com.warriortraining.mobile.entities;

import com.warriortraining.mobile.game.AttackBehavior;
import com.warriortraining.mobile.game.MovementBehavior;
import com.warriortraining.mobile.game.Vector2;

public final class Player {

    public final Vector2 position = new Vector2();
    public final Vector2 velocity = new Vector2();
    public final Vector2 aimDirection = new Vector2(1f, 0f);
    public float health = 140f;
    public float maxHealth = 140f;
    public float cooldownRemaining;
    public MovementBehavior movementBehavior;
    public AttackBehavior attackBehavior;

    public Player(MovementBehavior movementBehavior, AttackBehavior attackBehavior, float x, float y) {
        this.movementBehavior = movementBehavior;
        this.attackBehavior = attackBehavior;
        position.set(x, y);
    }

    public boolean canAttack() {
        return cooldownRemaining <= 0f;
    }

    public void setAttackBehavior(AttackBehavior behavior) {
        this.attackBehavior = behavior;
    }

    public void setMovementBehavior(MovementBehavior behavior) {
        this.movementBehavior = behavior;
    }
}