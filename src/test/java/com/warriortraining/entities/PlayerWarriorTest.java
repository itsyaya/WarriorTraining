package com.warriortraining.entities;

import com.warriortraining.behaviors.attack.GunAttackStrategy;
import com.warriortraining.behaviors.attack.SwordAttackStrategy;
import com.warriortraining.behaviors.movement.RunMovementStrategy;
import com.warriortraining.behaviors.movement.SneakMovementStrategy;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertSame;

class PlayerWarriorTest {

    @Test
    void playerCanSwapAttackAndMovementStrategies() {
        PlayerWarrior player = new PlayerWarrior(100.0, 100.0, SwordAttackStrategy.INSTANCE, RunMovementStrategy.INSTANCE);

        player.setAttackStrategy(GunAttackStrategy.INSTANCE);
        player.setMovementStrategy(SneakMovementStrategy.INSTANCE);

        assertSame(GunAttackStrategy.INSTANCE, player.getAttackStrategy());
        assertSame(SneakMovementStrategy.INSTANCE, player.getMovementStrategy());
    }
}