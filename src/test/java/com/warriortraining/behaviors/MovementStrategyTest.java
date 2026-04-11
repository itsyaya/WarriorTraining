package com.warriortraining.behaviors;

import com.warriortraining.behaviors.movement.RunMovementStrategy;
import com.warriortraining.behaviors.movement.SneakMovementStrategy;
import com.warriortraining.entities.CombatActor;
import com.warriortraining.entities.Team;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MovementStrategyTest {

    @Test
    void runMovementAcceleratesFasterThanSneak() {
        DummyActor runActor = new DummyActor();
        DummyActor sneakActor = new DummyActor();

        for (int frame = 0; frame < 12; frame++) {
            RunMovementStrategy.INSTANCE.applyMovement(runActor, 1.0, 0.0, 0.1);
            SneakMovementStrategy.INSTANCE.applyMovement(sneakActor, 1.0, 0.0, 0.1);
        }

        assertTrue(runActor.getSpeed() > sneakActor.getSpeed());
        assertTrue(RunMovementStrategy.INSTANCE.awarenessMultiplier() > SneakMovementStrategy.INSTANCE.awarenessMultiplier());
    }

    private static final class DummyActor extends CombatActor {

        private DummyActor() {
            super("dummy", Team.PLAYER, 0.0, 0.0, 10.0, 100.0);
        }
    }
}