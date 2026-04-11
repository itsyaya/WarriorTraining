package com.warriortraining.engine;

import com.warriortraining.behaviors.attack.AttackStyle;
import com.warriortraining.behaviors.attack.SwordAttackStrategy;
import com.warriortraining.behaviors.movement.RunMovementStrategy;
import com.warriortraining.engine.effects.FloatingText;
import com.warriortraining.engine.effects.ImpactPulse;
import com.warriortraining.entities.CombatActor;
import com.warriortraining.entities.EnemyRaider;
import com.warriortraining.entities.PlayerWarrior;
import com.warriortraining.entities.Projectile;
import com.warriortraining.entities.Team;
import com.warriortraining.input.InputState;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public final class GameWorld implements CombatWorld {

    private final double arenaWidth;
    private final double arenaHeight;
    private final Random random;
    private final List<EnemyRaider> enemies;
    private final List<Projectile> projectiles;
    private final List<ImpactPulse> impactPulses;
    private final List<FloatingText> floatingTexts;

    private PlayerWarrior player;
    private int enemiesDefeated;
    private int wave;
    private double elapsedTimeSeconds;
    private double spawnCooldown;
    private double screenShake;
    private double playerDamageFlash;

    public GameWorld(double arenaWidth, double arenaHeight) {
        this.arenaWidth = arenaWidth;
        this.arenaHeight = arenaHeight;
        this.random = new Random();
        this.enemies = new ArrayList<>();
        this.projectiles = new ArrayList<>();
        this.impactPulses = new ArrayList<>();
        this.floatingTexts = new ArrayList<>();
        resetRun();
    }

    public void resetRun() {
        enemies.clear();
        projectiles.clear();
        impactPulses.clear();
        floatingTexts.clear();
        elapsedTimeSeconds = 0.0;
        spawnCooldown = 0.8;
        screenShake = 0.0;
        playerDamageFlash = 0.0;
        enemiesDefeated = 0;
        wave = 1;

        player = new PlayerWarrior(arenaWidth * 0.24, arenaHeight * 0.5, SwordAttackStrategy.INSTANCE, RunMovementStrategy.INSTANCE);
        for (int i = 0; i < 4; i++) {
            spawnEnemy();
        }
    }

    public void update(double deltaTime, InputState inputState) {
        elapsedTimeSeconds += deltaTime;
        wave = 1 + enemiesDefeated / 4;

        player.update(deltaTime, inputState, this);
        for (EnemyRaider enemy : enemies) {
            if (enemy.isAlive()) {
                enemy.update(deltaTime, this, player);
            }
        }

        updateProjectiles(deltaTime);
        updateEffects(deltaTime);
        cleanupDefeatedEnemies();
        replenishEnemyWave(deltaTime);

        screenShake = Math.max(0.0, screenShake - deltaTime * 18.0);
        playerDamageFlash = Math.max(0.0, playerDamageFlash - deltaTime * 1.8);
    }

    public PlayerWarrior getPlayer() {
        return player;
    }

    public List<EnemyRaider> getEnemies() {
        return enemies;
    }

    public List<Projectile> getProjectiles() {
        return projectiles;
    }

    public List<ImpactPulse> getImpactPulses() {
        return impactPulses;
    }

    public List<FloatingText> getFloatingTexts() {
        return floatingTexts;
    }

    public int getEnemiesDefeated() {
        return enemiesDefeated;
    }

    public int getWave() {
        return wave;
    }

    public double getElapsedTimeSeconds() {
        return elapsedTimeSeconds;
    }

    public double getScreenShake() {
        return screenShake;
    }

    public double getPlayerDamageFlash() {
        return playerDamageFlash;
    }

    public boolean isPlayerDefeated() {
        return !player.isAlive();
    }

    @Override
    public CombatActor findNearestOpponentInArc(
        CombatActor attacker,
        double directionX,
        double directionY,
        double range,
        double halfAngleRadians
    ) {
        double[] direction = normalizedDirection(attacker, directionX, directionY);
        double minimumDot = Math.cos(halfAngleRadians);
        double maximumDistanceSquared = range * range;

        if (attacker.getTeam() == Team.PLAYER) {
            return findNearestEnemyInArc(attacker, direction[0], direction[1], minimumDot, maximumDistanceSquared);
        }

        return isActorInsideArc(attacker, player, direction[0], direction[1], minimumDot, maximumDistanceSquared) ? player : null;
    }

    @Override
    public void damageActor(Team sourceTeam, CombatActor target, double damage, double knockbackX, double knockbackY, AttackStyle style) {
        if (!target.isAlive()) {
            return;
        }

        double appliedDamage = target.applyDamage(damage);
        if (appliedDamage <= 0.0) {
            return;
        }

        target.velocity().add(knockbackX, knockbackY);
        target.setHitFlash(0.12);
        floatingTexts.add(new FloatingText("-" + Math.round(appliedDamage), target.getX(), target.getY() - target.getRadius(), 0.55, style));
        impactPulses.add(new ImpactPulse(target.getX(), target.getY(), target.getRadius() * 1.7, 0.22, style));
        screenShake = Math.max(screenShake, style.shakeMagnitude());

        if (target.getTeam() == Team.PLAYER) {
            playerDamageFlash = Math.max(playerDamageFlash, 0.58);
        }

        if (!target.isAlive() && sourceTeam == Team.PLAYER && target.getTeam() == Team.ENEMY) {
            enemiesDefeated++;
            impactPulses.add(new ImpactPulse(target.getX(), target.getY(), target.getRadius() * 2.8, 0.34, style));
        }
    }

    @Override
    public void spawnProjectile(Projectile projectile) {
        projectiles.add(projectile);
    }

    @Override
    public void spawnImpact(double x, double y, double radius, AttackStyle style) {
        impactPulses.add(new ImpactPulse(x, y, radius, 0.18, style));
    }

    @Override
    public double getArenaWidth() {
        return arenaWidth;
    }

    @Override
    public double getArenaHeight() {
        return arenaHeight;
    }

    private void updateProjectiles(double deltaTime) {
        for (int index = projectiles.size() - 1; index >= 0; index--) {
            Projectile projectile = projectiles.get(index);
            projectile.update(deltaTime);

            if (projectile.isExpired() || isOutsideArena(projectile)) {
                projectiles.remove(index);
                continue;
            }

            CombatActor hitTarget = findProjectileTarget(projectile);
            if (hitTarget != null) {
                damageActor(
                    projectile.getTeam(),
                    hitTarget,
                    projectile.getDamage(),
                    projectile.getVelocityX() * 0.16,
                    projectile.getVelocityY() * 0.16,
                    projectile.getStyle()
                );
                impactPulses.add(new ImpactPulse(projectile.getX(), projectile.getY(), 18.0, 0.14, projectile.getStyle()));
                projectiles.remove(index);
            }
        }
    }

    private void updateEffects(double deltaTime) {
        for (int index = impactPulses.size() - 1; index >= 0; index--) {
            ImpactPulse pulse = impactPulses.get(index);
            pulse.update(deltaTime);
            if (pulse.isExpired()) {
                impactPulses.remove(index);
            }
        }

        for (int index = floatingTexts.size() - 1; index >= 0; index--) {
            FloatingText text = floatingTexts.get(index);
            text.update(deltaTime);
            if (text.isExpired()) {
                floatingTexts.remove(index);
            }
        }
    }

    private void cleanupDefeatedEnemies() {
        for (int index = enemies.size() - 1; index >= 0; index--) {
            if (!enemies.get(index).isAlive()) {
                enemies.remove(index);
            }
        }
    }

    private void replenishEnemyWave(double deltaTime) {
        if (player.isAlive()) {
            spawnCooldown -= deltaTime;
            int desiredEnemyCount = Math.min(8, 3 + wave);
            if (enemies.size() < desiredEnemyCount && spawnCooldown <= 0.0) {
                spawnEnemy();
                spawnCooldown = Math.max(0.45, 1.35 - (wave * 0.08));
            }
        }
    }

    private CombatActor findProjectileTarget(Projectile projectile) {
        if (projectile.getTeam() == Team.PLAYER) {
            for (EnemyRaider enemy : enemies) {
                if (enemy.isAlive() && overlaps(projectile.getX(), projectile.getY(), projectile.getRadius(), enemy)) {
                    return enemy;
                }
            }
            return null;
        }

        if (player.isAlive() && overlaps(projectile.getX(), projectile.getY(), projectile.getRadius(), player)) {
            return player;
        }
        return null;
    }

    private boolean overlaps(double x, double y, double radius, CombatActor actor) {
        double dx = actor.getX() - x;
        double dy = actor.getY() - y;
        double totalRadius = actor.getRadius() + radius;
        return (dx * dx + dy * dy) <= totalRadius * totalRadius;
    }

    private boolean isOutsideArena(Projectile projectile) {
        return projectile.getX() < -20.0
            || projectile.getY() < -20.0
            || projectile.getX() > arenaWidth + 20.0
            || projectile.getY() > arenaHeight + 20.0;
    }

    private void spawnEnemy() {
        double margin = 64.0;
        double spawnX;
        double spawnY;
        int side = random.nextInt(4);

        switch (side) {
            case 0 -> {
                spawnX = margin;
                spawnY = 110.0 + random.nextDouble() * (arenaHeight - 220.0);
            }
            case 1 -> {
                spawnX = arenaWidth - margin;
                spawnY = 110.0 + random.nextDouble() * (arenaHeight - 220.0);
            }
            case 2 -> {
                spawnX = 110.0 + random.nextDouble() * (arenaWidth - 220.0);
                spawnY = margin;
            }
            default -> {
                spawnX = 110.0 + random.nextDouble() * (arenaWidth - 220.0);
                spawnY = arenaHeight - margin;
            }
        }

        enemies.add(new EnemyRaider(spawnX, spawnY, 72.0 + wave * 8.0, random.nextDouble() * Math.PI * 2.0));
        impactPulses.add(new ImpactPulse(spawnX, spawnY, 36.0, 0.25, AttackStyle.ENEMY_STRIKE));
    }

    private double[] normalizedDirection(CombatActor attacker, double directionX, double directionY) {
        double directionLength = Math.hypot(directionX, directionY);
        if (directionLength > 0.0001) {
            return new double[] {directionX / directionLength, directionY / directionLength};
        }
        return new double[] {attacker.getFacingX(), attacker.getFacingY()};
    }

    private CombatActor findNearestEnemyInArc(
        CombatActor attacker,
        double directionX,
        double directionY,
        double minimumDot,
        double maximumDistanceSquared
    ) {
        CombatActor nearest = null;
        double nearestDistanceSquared = maximumDistanceSquared;

        for (EnemyRaider enemy : enemies) {
            if (isActorInsideArc(attacker, enemy, directionX, directionY, minimumDot, nearestDistanceSquared)) {
                nearest = enemy;
                nearestDistanceSquared = squaredDistance(attacker, enemy);
            }
        }

        return nearest;
    }

    private boolean isActorInsideArc(
        CombatActor attacker,
        CombatActor target,
        double directionX,
        double directionY,
        double minimumDot,
        double maximumDistanceSquared
    ) {
        if (target == null || !target.isAlive()) {
            return false;
        }

        double offsetX = target.getX() - attacker.getX();
        double offsetY = target.getY() - attacker.getY();
        double distanceSquared = offsetX * offsetX + offsetY * offsetY;
        if (distanceSquared <= 0.0001 || distanceSquared > maximumDistanceSquared) {
            return false;
        }

        double distance = Math.sqrt(distanceSquared);
        double dot = (offsetX * directionX + offsetY * directionY) / distance;
        return dot >= minimumDot;
    }

    private double squaredDistance(CombatActor left, CombatActor right) {
        double offsetX = right.getX() - left.getX();
        double offsetY = right.getY() - left.getY();
        return offsetX * offsetX + offsetY * offsetY;
    }
}