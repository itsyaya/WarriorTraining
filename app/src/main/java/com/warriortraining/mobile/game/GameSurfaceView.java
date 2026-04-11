package com.warriortraining.mobile.game;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.warriortraining.mobile.audio.GameAudioEngine;
import com.warriortraining.mobile.config.GameConfig;
import com.warriortraining.mobile.input.TouchController;
import com.warriortraining.mobile.persistence.GamePreferences;

public final class GameSurfaceView extends SurfaceView implements SurfaceHolder.Callback {

    private final GameWorld world = new GameWorld();
    private final GameRenderer renderer = new GameRenderer();
    private final TouchController touchController = new TouchController();
    private final GameAudioEngine audioEngine = new GameAudioEngine();
    private GamePreferences preferences;
    private RenderThread renderThread;
    private boolean attackLatch;

    public GameSurfaceView(Context context, AttributeSet attrs) {
        super(context, attrs);
        getHolder().addCallback(this);
        setFocusable(true);
    }

    public void initialize(GamePreferences gamePreferences) {
        this.preferences = gamePreferences;
        audioEngine.bindPreferences(gamePreferences);
        world.reset();
    }

    @Override
    public void surfaceCreated(SurfaceHolder holder) {
        startLoop();
        audioEngine.resumeMusic();
    }

    @Override
    public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
        touchController.setLayout(width, height);
    }

    @Override
    public void surfaceDestroyed(SurfaceHolder holder) {
        stopLoop();
        audioEngine.pauseMusic();
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        boolean handled = touchController.onTouchEvent(event);
        if (event.getActionMasked() == MotionEvent.ACTION_DOWN || event.getActionMasked() == MotionEvent.ACTION_POINTER_DOWN) {
            float x = event.getX(event.getActionIndex());
            float y = event.getY(event.getActionIndex());
            float width = getWidth();
            float height = getHeight();
            if (insideCircle(x, y, width * 0.68f, height * 0.83f, 68f)) {
                world.toggleWeapon();
                audioEngine.playUi();
            } else if (insideCircle(x, y, width * 0.56f, height * 0.83f, 68f)) {
                world.toggleMovement();
                audioEngine.playUi();
            }
        }
        return handled || super.onTouchEvent(event);
    }

    public void pauseGame() {
        world.setPaused(true);
        audioEngine.pauseMusic();
    }

    public void resumeGame() {
        world.setPaused(false);
        audioEngine.resumeMusic();
    }

    public void restartGame() {
        world.reset();
        if (preferences != null) {
            preferences.updateBestScore(world.kills());
        }
    }

    public int currentKills() {
        return world.kills();
    }

    public void releaseAudio() {
        audioEngine.release();
    }

    private void update(float dt) {
        float worldTouchX = touchController.actionX() * GameConfig.WORLD_WIDTH / Math.max(1f, getWidth());
        float worldTouchY = touchController.actionY() * GameConfig.WORLD_HEIGHT / Math.max(1f, getHeight());
        boolean attackPressed = touchController.hasActionTouch()
            && insideCircle(
                touchController.actionX(),
                touchController.actionY(),
                getWidth() * 0.82f,
                getHeight() * 0.77f,
                82f
            );

        if (attackPressed && !attackLatch && world.player().canAttack()) {
            audioEngine.playAttack();
        }
        attackLatch = attackPressed;

        float oldHealth = world.player().health;
        world.update(dt, touchController.movement(), attackPressed, worldTouchX, worldTouchY);
        if (world.player().health < oldHealth) {
            audioEngine.playHit();
        }
        if (world.isGameOver() && preferences != null) {
            preferences.updateBestScore(world.kills());
        }
    }

    private void drawFrame() {
        Canvas canvas = getHolder().lockCanvas();
        if (canvas == null) {
            return;
        }
        renderer.render(canvas, world, touchController);
        getHolder().unlockCanvasAndPost(canvas);
    }

    private void startLoop() {
        if (renderThread != null) {
            return;
        }
        renderThread = new RenderThread();
        renderThread.running = true;
        renderThread.start();
    }

    private void stopLoop() {
        if (renderThread == null) {
            return;
        }
        renderThread.running = false;
        try {
            renderThread.join();
        } catch (InterruptedException ignored) {
            Thread.currentThread().interrupt();
        }
        renderThread = null;
    }

    private boolean insideCircle(float x, float y, float cx, float cy, float radius) {
        float dx = x - cx;
        float dy = y - cy;
        return dx * dx + dy * dy <= radius * radius;
    }

    private final class RenderThread extends Thread {
        private boolean running;

        @Override
        public void run() {
            long previous = System.nanoTime();
            long frameTimeNanos = (long) (1_000_000_000f / GameConfig.TARGET_FPS);
            while (running) {
                long now = System.nanoTime();
                float dt = Math.min((now - previous) / 1_000_000_000f, 1f / 30f);
                previous = now;

                update(dt);
                drawFrame();

                long elapsed = System.nanoTime() - now;
                long sleepNanos = frameTimeNanos - elapsed;
                if (sleepNanos > 0) {
                    try {
                        Thread.sleep(sleepNanos / 1_000_000L, (int) (sleepNanos % 1_000_000L));
                    } catch (InterruptedException ignored) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
    }
}