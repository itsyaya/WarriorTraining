package com.warriortraining.engine;

import com.warriortraining.behaviors.attack.AttackStyle;
import com.warriortraining.behaviors.attack.GunAttackStrategy;
import com.warriortraining.behaviors.attack.RaiderClawAttackStrategy;
import com.warriortraining.behaviors.attack.SwordAttackStrategy;
import com.warriortraining.behaviors.movement.SneakMovementStrategy;
import com.warriortraining.engine.effects.FloatingText;
import com.warriortraining.engine.effects.ImpactPulse;
import com.warriortraining.entities.CombatActor;
import com.warriortraining.entities.EnemyRaider;
import com.warriortraining.entities.PlayerWarrior;
import com.warriortraining.entities.Projectile;
import com.warriortraining.util.MathUtil;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.ArcType;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;

public final class GameRenderer {

    private static final Color SCREEN_BG_TOP = Color.web("#07131d");
    private static final Color SCREEN_BG_BOTTOM = Color.web("#02060a");
    private static final Color ARENA_BG_TOP = Color.web("#0b1a24");
    private static final Color ARENA_BG_BOTTOM = Color.web("#112733");
    private static final Color GRID_COLOR = Color.web("#7dc4b522");
    private static final Color BORDER_COLOR = Color.web("#d7f4ec55");
    private static final Color SHADOW_COLOR = Color.web("#00000066");
    private static final Color PLAYER_BODY = Color.web("#f4e9c9");
    private static final Color PLAYER_ARMOR = Color.web("#18384d");
    private static final Color RUN_ACCENT = Color.web("#59e1d2");
    private static final Color SNEAK_ACCENT = Color.web("#f5bb5a");
    private static final Color SWORD_ACCENT = Color.web("#f96854");
    private static final Color GUN_ACCENT = Color.web("#82c9ff");
    private static final Color ENEMY_BODY = Color.web("#f26a4b");
    private static final Color ENEMY_CORE = Color.web("#5b0f19");
    private static final Font FLOATING_TEXT_FONT = Font.font("Avenir Next", FontWeight.BOLD, 22.0);

    private final double logicalWidth;
    private final double logicalHeight;

    public GameRenderer(double logicalWidth, double logicalHeight) {
        this.logicalWidth = logicalWidth;
        this.logicalHeight = logicalHeight;
    }

    public void render(GraphicsContext graphicsContext, GameWorld world, double canvasWidth, double canvasHeight) {
        if (canvasWidth <= 1.0 || canvasHeight <= 1.0) {
            return;
        }

        drawScreenBackground(graphicsContext, canvasWidth, canvasHeight);

        double scale = Math.min(canvasWidth / logicalWidth, canvasHeight / logicalHeight);
        double viewportWidth = logicalWidth * scale;
        double viewportHeight = logicalHeight * scale;
        double offsetX = (canvasWidth - viewportWidth) * 0.5;
        double offsetY = (canvasHeight - viewportHeight) * 0.5;
        double shakeX = Math.sin(world.getElapsedTimeSeconds() * 42.0) * world.getScreenShake();
        double shakeY = Math.cos(world.getElapsedTimeSeconds() * 37.0) * world.getScreenShake() * 0.7;

        graphicsContext.save();
        graphicsContext.translate(offsetX + shakeX, offsetY + shakeY);
        graphicsContext.scale(scale, scale);

        drawArena(graphicsContext);

        for (ImpactPulse pulse : world.getImpactPulses()) {
            drawImpactPulse(graphicsContext, pulse);
        }

        for (Projectile projectile : world.getProjectiles()) {
            drawProjectile(graphicsContext, projectile);
        }

        drawPlayer(graphicsContext, world.getPlayer(), world.getElapsedTimeSeconds());
        for (EnemyRaider enemy : world.getEnemies()) {
            drawEnemy(graphicsContext, enemy, world.getElapsedTimeSeconds());
        }

        for (FloatingText floatingText : world.getFloatingTexts()) {
            drawFloatingText(graphicsContext, floatingText);
        }

        graphicsContext.setStroke(BORDER_COLOR);
        graphicsContext.setLineWidth(5.0);
        graphicsContext.strokeRoundRect(18.0, 18.0, logicalWidth - 36.0, logicalHeight - 36.0, 24.0, 24.0);
        graphicsContext.restore();

        if (world.getPlayerDamageFlash() > 0.0) {
            graphicsContext.setFill(Color.color(1.0, 0.25, 0.15, Math.min(0.26, world.getPlayerDamageFlash() * 0.18)));
            graphicsContext.fillRect(0.0, 0.0, canvasWidth, canvasHeight);
        }
    }

    private void drawScreenBackground(GraphicsContext graphicsContext, double canvasWidth, double canvasHeight) {
        graphicsContext.setFill(new LinearGradient(
            0.0,
            0.0,
            0.0,
            1.0,
            true,
            CycleMethod.NO_CYCLE,
            new Stop(0.0, SCREEN_BG_TOP),
            new Stop(1.0, SCREEN_BG_BOTTOM)
        ));
        graphicsContext.fillRect(0.0, 0.0, canvasWidth, canvasHeight);
    }

    private void drawArena(GraphicsContext graphicsContext) {
        graphicsContext.setFill(new LinearGradient(
            0.0,
            0.0,
            logicalWidth,
            logicalHeight,
            false,
            CycleMethod.NO_CYCLE,
            new Stop(0.0, ARENA_BG_TOP),
            new Stop(1.0, ARENA_BG_BOTTOM)
        ));
        graphicsContext.fillRoundRect(20.0, 20.0, logicalWidth - 40.0, logicalHeight - 40.0, 26.0, 26.0);

        graphicsContext.setStroke(GRID_COLOR);
        graphicsContext.setLineWidth(1.0);
        for (double x = 60.0; x < logicalWidth - 60.0; x += 80.0) {
            graphicsContext.strokeLine(x, 50.0, x, logicalHeight - 50.0);
        }
        for (double y = 60.0; y < logicalHeight - 60.0; y += 80.0) {
            graphicsContext.strokeLine(50.0, y, logicalWidth - 50.0, y);
        }

        graphicsContext.setStroke(Color.web("#93f0d033"));
        graphicsContext.setLineWidth(2.5);
        graphicsContext.strokeOval(logicalWidth * 0.5 - 110.0, logicalHeight * 0.5 - 110.0, 220.0, 220.0);
        graphicsContext.strokeOval(logicalWidth * 0.5 - 250.0, logicalHeight * 0.5 - 250.0, 500.0, 500.0);
    }

    private void drawPlayer(GraphicsContext graphicsContext, PlayerWarrior player, double worldTime) {
        double motionPulse = Math.sin(player.getStrideTime() * player.getMovementStrategy().animationTempo()) * 3.0;
        double attackIntensity = MathUtil.clamp01(player.getAttackAnimationRemaining() / Math.max(0.01, player.getAttackStrategy().attackAnimationSeconds()));
        Color moveAccent = player.getMovementStrategy() == SneakMovementStrategy.INSTANCE ? SNEAK_ACCENT : RUN_ACCENT;
        Color attackAccent = player.getAttackStrategy() == GunAttackStrategy.INSTANCE ? GUN_ACCENT : SWORD_ACCENT;

        graphicsContext.setFill(Color.color(moveAccent.getRed(), moveAccent.getGreen(), moveAccent.getBlue(), 0.12));
        graphicsContext.fillOval(player.getX() - 38.0, player.getY() - 38.0, 76.0, 76.0);

        graphicsContext.setFill(SHADOW_COLOR);
        graphicsContext.fillOval(player.getX() - 22.0, player.getY() + 18.0, 44.0, 14.0);

        drawAttackGesture(graphicsContext, player, attackIntensity, attackAccent);

        double bodyY = player.getY() - 8.0 + motionPulse;
        graphicsContext.setFill(new RadialGradient(
            0.0,
            0.0,
            player.getX() - 6.0,
            bodyY - 8.0,
            34.0,
            false,
            CycleMethod.NO_CYCLE,
            new Stop(0.0, PLAYER_BODY),
            new Stop(1.0, PLAYER_ARMOR)
        ));
        graphicsContext.fillOval(player.getX() - 24.0, bodyY - 24.0, 48.0, 48.0);

        graphicsContext.setFill(PLAYER_BODY);
        graphicsContext.fillOval(player.getX() - 11.0, bodyY - 34.0, 22.0, 22.0);

        graphicsContext.setStroke(moveAccent);
        graphicsContext.setLineWidth(4.0);
        graphicsContext.strokeLine(
            player.getX() - player.getFacingY() * 8.0,
            bodyY + 8.0,
            player.getX() + player.getFacingY() * 8.0,
            bodyY + 20.0 + Math.sin(worldTime * 5.0) * 2.0
        );

        graphicsContext.setStroke(attackAccent);
        graphicsContext.setLineWidth(5.0);
        graphicsContext.strokeLine(
            player.getX(),
            bodyY,
            player.getX() + player.getFacingX() * 24.0,
            bodyY + player.getFacingY() * 24.0
        );

        drawHealthBar(graphicsContext, player, Color.web("#fa8468"), Color.web("#f3f5f9"));
    }

    private void drawEnemy(GraphicsContext graphicsContext, EnemyRaider enemy, double worldTime) {
        double motionPulse = Math.sin(enemy.getStrideTime() * enemy.getMovementStrategy().animationTempo() + worldTime) * 2.5;
        double attackIntensity = MathUtil.clamp01(enemy.getAttackAnimationRemaining() / Math.max(0.01, enemy.getAttackStrategy().attackAnimationSeconds()));

        graphicsContext.setFill(Color.web("#0000005b"));
        graphicsContext.fillOval(enemy.getX() - 20.0, enemy.getY() + 16.0, 40.0, 12.0);

        drawAttackGesture(graphicsContext, enemy, attackIntensity, Color.web("#ff8e68"));

        double bodyY = enemy.getY() - 6.0 + motionPulse;
        graphicsContext.setFill(new RadialGradient(
            0.0,
            0.0,
            enemy.getX() - 4.0,
            bodyY - 8.0,
            28.0,
            false,
            CycleMethod.NO_CYCLE,
            new Stop(0.0, ENEMY_BODY),
            new Stop(1.0, ENEMY_CORE)
        ));
        graphicsContext.fillRoundRect(enemy.getX() - 18.0, bodyY - 18.0, 36.0, 36.0, 12.0, 12.0);

        graphicsContext.setFill(Color.web("#f7d1bc"));
        graphicsContext.fillOval(enemy.getX() - 8.0, bodyY - 26.0, 16.0, 16.0);

        graphicsContext.setStroke(Color.web("#ffe0bf"));
        graphicsContext.setLineWidth(3.0);
        graphicsContext.strokeLine(
            enemy.getX(),
            bodyY,
            enemy.getX() + enemy.getFacingX() * 18.0,
            bodyY + enemy.getFacingY() * 18.0
        );

        drawHealthBar(graphicsContext, enemy, Color.web("#ef6a5d"), Color.web("#fbe9d5"));
    }

    private void drawAttackGesture(GraphicsContext graphicsContext, CombatActor actor, double attackIntensity, Color accent) {
        if (attackIntensity <= 0.0) {
            return;
        }

        double angle = Math.toDegrees(Math.atan2(actor.getFacingY(), actor.getFacingX()));
        graphicsContext.setStroke(Color.color(accent.getRed(), accent.getGreen(), accent.getBlue(), 0.85 * attackIntensity));
        graphicsContext.setLineWidth(5.0 + attackIntensity * 2.0);

        if (actor instanceof PlayerWarrior player && player.getAttackStrategy() == SwordAttackStrategy.INSTANCE) {
            graphicsContext.strokeArc(
                actor.getX() - 46.0,
                actor.getY() - 46.0,
                92.0,
                92.0,
                angle - 62.0,
                124.0,
                ArcType.OPEN
            );
        } else if (actor instanceof PlayerWarrior player && player.getAttackStrategy() == GunAttackStrategy.INSTANCE) {
            graphicsContext.strokeLine(
                actor.getX() + actor.getFacingX() * 20.0,
                actor.getY() + actor.getFacingY() * 20.0,
                actor.getX() + actor.getFacingX() * (44.0 + attackIntensity * 18.0),
                actor.getY() + actor.getFacingY() * (44.0 + attackIntensity * 18.0)
            );
        } else if (actor instanceof EnemyRaider enemy && enemy.getAttackStrategy() == RaiderClawAttackStrategy.INSTANCE) {
            graphicsContext.strokeArc(
                actor.getX() - 34.0,
                actor.getY() - 34.0,
                68.0,
                68.0,
                angle - 70.0,
                140.0,
                ArcType.OPEN
            );
        }
    }

    private void drawHealthBar(GraphicsContext graphicsContext, CombatActor actor, Color fillColor, Color outlineColor) {
        double barWidth = actor.getRadius() * 2.2;
        double barX = actor.getX() - barWidth * 0.5;
        double barY = actor.getY() - actor.getRadius() - 18.0;

        graphicsContext.setFill(Color.web("#0c1017cc"));
        graphicsContext.fillRoundRect(barX, barY, barWidth, 6.0, 6.0, 6.0);
        graphicsContext.setFill(fillColor.interpolate(Color.WHITE, actor.getHitFlashRemaining() > 0.0 ? 0.25 : 0.0));
        graphicsContext.fillRoundRect(barX, barY, barWidth * actor.getHealthRatio(), 6.0, 6.0, 6.0);
        graphicsContext.setStroke(outlineColor);
        graphicsContext.setLineWidth(1.0);
        graphicsContext.strokeRoundRect(barX, barY, barWidth, 6.0, 6.0, 6.0);
    }

    private void drawProjectile(GraphicsContext graphicsContext, Projectile projectile) {
        Color projectileColor = colorForStyle(projectile.getStyle());
        graphicsContext.setStroke(Color.color(projectileColor.getRed(), projectileColor.getGreen(), projectileColor.getBlue(), 0.35));
        graphicsContext.setLineWidth(3.0);
        graphicsContext.strokeLine(
            projectile.getX(),
            projectile.getY(),
            projectile.getX() - projectile.getVelocityX() * 0.025,
            projectile.getY() - projectile.getVelocityY() * 0.025
        );

        graphicsContext.setFill(projectileColor);
        graphicsContext.fillOval(
            projectile.getX() - projectile.getRadius(),
            projectile.getY() - projectile.getRadius(),
            projectile.getRadius() * 2.0,
            projectile.getRadius() * 2.0
        );
    }

    private void drawImpactPulse(GraphicsContext graphicsContext, ImpactPulse pulse) {
        double lifeRatio = pulse.getLifeRatio();
        double scale = 1.0 + (1.0 - lifeRatio) * 0.8;
        double radius = pulse.getBaseRadius() * scale;
        Color color = colorForStyle(pulse.getStyle());

        graphicsContext.setStroke(Color.color(color.getRed(), color.getGreen(), color.getBlue(), lifeRatio * 0.55));
        graphicsContext.setLineWidth(3.0 * lifeRatio + 1.0);
        graphicsContext.strokeOval(pulse.getX() - radius, pulse.getY() - radius, radius * 2.0, radius * 2.0);

        graphicsContext.setFill(Color.color(color.getRed(), color.getGreen(), color.getBlue(), lifeRatio * 0.12));
        graphicsContext.fillOval(pulse.getX() - radius * 0.6, pulse.getY() - radius * 0.6, radius * 1.2, radius * 1.2);
    }

    private void drawFloatingText(GraphicsContext graphicsContext, FloatingText floatingText) {
        Color color = colorForStyle(floatingText.getStyle());
        graphicsContext.setFont(FLOATING_TEXT_FONT);
        graphicsContext.setFill(Color.color(color.getRed(), color.getGreen(), color.getBlue(), floatingText.getOpacity()));
        graphicsContext.fillText(floatingText.getText(), floatingText.getX(), floatingText.getY());
        graphicsContext.setStroke(Color.color(0.02, 0.02, 0.04, floatingText.getOpacity() * 0.7));
        graphicsContext.setLineWidth(0.8);
        graphicsContext.strokeText(floatingText.getText(), floatingText.getX(), floatingText.getY());
    }

    private Color colorForStyle(AttackStyle style) {
        return switch (style) {
            case BLADE -> SWORD_ACCENT;
            case BALLISTIC -> GUN_ACCENT;
            case ENEMY_STRIKE -> ENEMY_BODY;
        };
    }
}