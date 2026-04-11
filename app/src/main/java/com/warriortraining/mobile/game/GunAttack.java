package com.warriortraining.mobile.game;

public final class GunAttack implements AttackBehavior {
    @Override
    public float cooldownSeconds() {
        return 0.2f;
    }

    @Override
    public float damage() {
        return 14f;
    }

    @Override
    public float range() {
        return 700f;
    }

    @Override
    public String name() {
        return "Gun";
    }
}