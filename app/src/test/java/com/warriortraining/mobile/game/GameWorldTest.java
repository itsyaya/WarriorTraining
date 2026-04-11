package com.warriortraining.mobile.game;

import org.junit.Assert;
import org.junit.Test;

public final class GameWorldTest {

    @Test
    public void togglesStrategiesAtRuntime() {
        GameWorld world = new GameWorld();
        world.reset();

        String initialWeapon = world.player().attackBehavior.name();
        String initialMove = world.player().movementBehavior.name();

        world.toggleWeapon();
        world.toggleMovement();

        Assert.assertNotEquals(initialWeapon, world.player().attackBehavior.name());
        Assert.assertNotEquals(initialMove, world.player().movementBehavior.name());
    }
}