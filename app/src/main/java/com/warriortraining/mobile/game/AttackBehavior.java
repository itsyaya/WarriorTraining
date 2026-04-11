package com.warriortraining.mobile.game;

public interface AttackBehavior {
    float cooldownSeconds();
    float damage();
    float range();
    String name();
}