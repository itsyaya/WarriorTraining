package com.warriortraining.engine;

import java.util.function.DoubleConsumer;
import javafx.animation.AnimationTimer;

public final class GameLoop extends AnimationTimer {

    private static final double MAX_FRAME_DELTA = 1.0 / 30.0;

    private final DoubleConsumer updateStep;
    private final Runnable renderStep;
    private long lastFrameNanos = -1L;

    public GameLoop(DoubleConsumer updateStep, Runnable renderStep) {
        this.updateStep = updateStep;
        this.renderStep = renderStep;
    }

    @Override
    public void handle(long now) {
        if (lastFrameNanos < 0L) {
            lastFrameNanos = now;
            renderStep.run();
            return;
        }

        double deltaTime = Math.min((now - lastFrameNanos) / 1_000_000_000.0, MAX_FRAME_DELTA);
        lastFrameNanos = now;
        updateStep.accept(deltaTime);
        renderStep.run();
    }

    public void resetClock() {
        lastFrameNanos = -1L;
    }
}