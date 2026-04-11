package com.warriortraining.mobile.game;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import com.warriortraining.mobile.config.GameConfig;
import com.warriortraining.mobile.entities.Enemy;
import com.warriortraining.mobile.entities.Projectile;
import com.warriortraining.mobile.input.TouchController;

public final class GameRenderer {

    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF arenaRect = new RectF();

    public void render(Canvas canvas, GameWorld world, TouchController touchController) {
        float scaleX = canvas.getWidth() / GameConfig.WORLD_WIDTH;
        float scaleY = canvas.getHeight() / GameConfig.WORLD_HEIGHT;
        canvas.save();
        canvas.scale(scaleX, scaleY);

        paint.setColor(Color.rgb(9, 19, 29));
        canvas.drawRect(0, 0, GameConfig.WORLD_WIDTH, GameConfig.WORLD_HEIGHT, paint);

        arenaRect.set(24, 24, GameConfig.WORLD_WIDTH - 24, GameConfig.WORLD_HEIGHT - 24);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(Color.rgb(16, 36, 48));
        canvas.drawRoundRect(arenaRect, 30, 30, paint);

        paint.setStyle(Paint.Style.FILL);
        paint.setColor(Color.rgb(80, 230, 202));
        canvas.drawCircle(world.player().position.x, world.player().position.y, GameConfig.PLAYER_RADIUS, paint);

        paint.setColor(Color.rgb(242, 98, 85));
        for (Enemy enemy : world.enemies()) {
            if (enemy.isAlive()) {
                canvas.drawCircle(enemy.position.x, enemy.position.y, GameConfig.ENEMY_RADIUS, paint);
            }
        }

        paint.setColor(Color.rgb(254, 216, 120));
        for (Projectile projectile : world.projectiles()) {
            canvas.drawCircle(projectile.position.x, projectile.position.y, 10f, paint);
        }

        drawHud(canvas, world);
        drawTouchUi(canvas, world, touchController);

        canvas.restore();
    }

    private void drawHud(Canvas canvas, GameWorld world) {
        paint.setColor(Color.WHITE);
        paint.setTextSize(42f);
        canvas.drawText("Kills: " + world.kills(), 60f, 70f, paint);
        canvas.drawText("Weapon: " + world.player().attackBehavior.name(), 60f, 120f, paint);
        canvas.drawText("Move: " + world.player().movementBehavior.name(), 60f, 170f, paint);

        float ratio = world.player().health / world.player().maxHealth;
        paint.setColor(Color.argb(210, 18, 18, 18));
        canvas.drawRoundRect(60f, 200f, 520f, 236f, 10f, 10f, paint);
        paint.setColor(Color.rgb(255, 111, 92));
        canvas.drawRoundRect(60f, 200f, 60f + 460f * ratio, 236f, 10f, 10f, paint);

        if (world.isGameOver()) {
            paint.setColor(Color.argb(220, 0, 0, 0));
            canvas.drawRect(0f, 0f, GameConfig.WORLD_WIDTH, GameConfig.WORLD_HEIGHT, paint);
            paint.setColor(Color.WHITE);
            paint.setTextSize(76f);
            canvas.drawText("Run Failed", GameConfig.WORLD_WIDTH * 0.39f, GameConfig.WORLD_HEIGHT * 0.5f, paint);
            paint.setTextSize(42f);
            canvas.drawText("Tap pause and restart from menu", GameConfig.WORLD_WIDTH * 0.33f, GameConfig.WORLD_HEIGHT * 0.56f, paint);
        }
    }

    private void drawTouchUi(Canvas canvas, GameWorld world, TouchController touchController) {
        float joyX = GameConfig.WORLD_WIDTH * 0.18f;
        float joyY = GameConfig.WORLD_HEIGHT * 0.78f;
        paint.setColor(Color.argb(80, 255, 255, 255));
        canvas.drawCircle(joyX, joyY, 130f, paint);
        canvas.drawCircle(
            joyX + touchController.movement().x * 95f,
            joyY + touchController.movement().y * 95f,
            52f,
            paint
        );

        drawCircleButton(canvas, GameConfig.WORLD_WIDTH * 0.82f, GameConfig.WORLD_HEIGHT * 0.77f, 82f, "ATK");
        drawCircleButton(canvas, GameConfig.WORLD_WIDTH * 0.68f, GameConfig.WORLD_HEIGHT * 0.83f, 68f, "WPN");
        drawCircleButton(canvas, GameConfig.WORLD_WIDTH * 0.56f, GameConfig.WORLD_HEIGHT * 0.83f, 68f, "MOV");
    }

    private void drawCircleButton(Canvas canvas, float x, float y, float radius, String text) {
        paint.setColor(Color.argb(120, 255, 255, 255));
        canvas.drawCircle(x, y, radius, paint);
        paint.setColor(Color.BLACK);
        paint.setTextSize(34f);
        canvas.drawText(text, x - 30f, y + 12f, paint);
    }
}