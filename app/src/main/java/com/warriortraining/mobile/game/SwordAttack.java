package com.warriortraining.mobile.game;

public final class SwordAttack implements AttackBehavior {
    @Override
    public float cooldownSeconds() {
        return 0.45f;
    }

    @Override
    public float damage() {
        return 28f;
    }

    @Override
    public float range() {
        return 140f;
    }

    @Override
    public String name() {
        return "Sword";
    }
}