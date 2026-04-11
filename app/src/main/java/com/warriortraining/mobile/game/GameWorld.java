package com.warriortraining.mobile.game;

import com.warriortraining.mobile.config.GameConfig;
import com.warriortraining.mobile.entities.Enemy;
import com.warriortraining.mobile.entities.Player;
import com.warriortraining.mobile.entities.Projectile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public final class GameWorld {

    private final Random random = new Random();
    private final List<Enemy> enemies = new ArrayList<>();
    private final List<Projectile> projectiles = new ArrayList<>();
    private final MovementBehavior runMovement = new RunMovement();
    private final MovementBehavior sneakMovement = new SneakMovement();
    private final AttackBehavior swordAttack = new SwordAttack();
    private final AttackBehavior gunAttack = new GunAttack();

    private final Player player = new Player(runMovement, swordAttack, GameConfig.WORLD_WIDTH * 0.3f, GameConfig.WORLD_HEIGHT * 0.5f);
    private float enemySpawnCooldown = 0.8f;
    private int kills;
    private boolean paused;

    public void reset() {
        enemies.clear();
        projectiles.clear();
        player.position.set(GameConfig.WORLD_WIDTH * 0.3f, GameConfig.WORLD_HEIGHT * 0.5f);
        player.health = player.maxHealth;
        player.velocity.set(0f, 0f);
        player.setMovementBehavior(runMovement);
        player.setAttackBehavior(swordAttack);
        player.cooldownRemaining = 0f;
        kills = 0;
        paused = false;
    }

    public void update(float dt, Vector2 movementInput, boolean attackPressed, float aimX, float aimY) {
        if (paused || isGameOver()) {
            return;
        }

        player.cooldownRemaining = Math.max(0f, player.cooldownRemaining - dt);
        applyPlayerMovement(dt, movementInput);
        if (attackPressed && player.canAttack()) {
            attack(aimX, aimY);
            player.cooldownRemaining = player.attackBehavior.cooldownSeconds();
        }

        updateProjectiles(dt);
        updateEnemies(dt);
        spawnEnemies(dt);
    }

    private void applyPlayerMovement(float dt, Vector2 movementInput) {
        float targetX = movementInput.x * player.movementBehavior.maxSpeed();
        float targetY = movementInput.y * player.movementBehavior.maxSpeed();
        float blend = Math.min(1f, player.movementBehavior.acceleration() * dt);
        player.velocity.x += (targetX - player.velocity.x) * blend;
        player.velocity.y += (targetY - player.velocity.y) * blend;
        player.position.x = clamp(player.position.x + player.velocity.x * dt, GameConfig.PLAYER_RADIUS, GameConfig.WORLD_WIDTH - GameConfig.PLAYER_RADIUS);
        player.position.y = clamp(player.position.y + player.velocity.y * dt, GameConfig.PLAYER_RADIUS, GameConfig.WORLD_HEIGHT - GameConfig.PLAYER_RADIUS);
        if (Math.abs(movementInput.x) > 0.01f || Math.abs(movementInput.y) > 0.01f) {
            player.aimDirection.set(movementInput.x, movementInput.y).normalize();
        }
    }

    private void attack(float aimX, float aimY) {
        Vector2 aim = new Vector2(aimX - player.position.x, aimY - player.position.y).normalize();
        if (aim.length() < 0.1f) {
            aim = player.aimDirection;
        }

        if (player.attackBehavior instanceof GunAttack) {
            projectiles.add(new Projectile(
                player.position.x,
                player.position.y,
                aim.x * 980f,
                aim.y * 980f,
                player.attackBehavior.damage(),
                1.1f
            ));
            return;
        }

        for (Enemy enemy : enemies) {
            if (!enemy.isAlive()) {
                continue;
            }
            float dx = enemy.position.x - player.position.x;
            float dy = enemy.position.y - player.position.y;
            float distance = (float) Math.hypot(dx, dy);
            if (distance <= player.attackBehavior.range()) {
                enemy.health -= player.attackBehavior.damage();
                if (!enemy.isAlive()) {
                    kills++;
                }
            }
        }
    }

    private void updateEnemies(float dt) {
        for (Enemy enemy : enemies) {
            if (!enemy.isAlive()) {
                continue;
            }
            float dx = player.position.x - enemy.position.x;
            float dy = player.position.y - enemy.position.y;
            float distance = (float) Math.hypot(dx, dy);
            if (distance < 0.001f) {
                continue;
            }
            float nx = dx / distance;
            float ny = dy / distance;
            enemy.velocity.x = nx * enemy.speed;
            enemy.velocity.y = ny * enemy.speed;
            enemy.position.x += enemy.velocity.x * dt;
            enemy.position.y += enemy.velocity.y * dt;

            if (distance < GameConfig.PLAYER_RADIUS + GameConfig.ENEMY_RADIUS + 8f) {
                player.health = Math.max(0f, player.health - 18f * dt);
            }
        }
    }

    private void updateProjectiles(float dt) {
        Iterator<Projectile> iterator = projectiles.iterator();
        while (iterator.hasNext()) {
            Projectile projectile = iterator.next();
            projectile.lifetime -= dt;
            projectile.position.x += projectile.velocity.x * dt;
            projectile.position.y += projectile.velocity.y * dt;
            boolean remove = projectile.lifetime <= 0f;

            if (!remove) {
                for (Enemy enemy : enemies) {
                    if (!enemy.isAlive()) {
                        continue;
                    }
                    float dx = projectile.position.x - enemy.position.x;
                    float dy = projectile.position.y - enemy.position.y;
                    float collision = (float) Math.hypot(dx, dy);
                    if (collision <= GameConfig.ENEMY_RADIUS + 12f) {
                        enemy.health -= projectile.damage;
                        if (!enemy.isAlive()) {
                            kills++;
                        }
                        remove = true;
                        break;
                    }
                }
            }

            if (remove) {
                iterator.remove();
            }
        }
    }

    private void spawnEnemies(float dt) {
        enemySpawnCooldown -= dt;
        if (enemySpawnCooldown > 0f || enemies.size() >= GameConfig.MAX_ENEMIES) {
            return;
        }
        enemySpawnCooldown = Math.max(0.35f, 1.3f - kills * 0.02f);
        float y = 100f + random.nextFloat() * (GameConfig.WORLD_HEIGHT - 200f);
        enemies.add(new Enemy(GameConfig.WORLD_WIDTH - 80f, y));
    }

    public void toggleWeapon() {
        player.setAttackBehavior(player.attackBehavior instanceof GunAttack ? swordAttack : gunAttack);
    }

    public void toggleMovement() {
        player.setMovementBehavior(player.movementBehavior instanceof SneakMovement ? runMovement : sneakMovement);
    }

    public List<Enemy> enemies() {
        return enemies;
    }

    public List<Projectile> projectiles() {
        return projectiles;
    }

    public Player player() {
        return player;
    }

    public int kills() {
        return kills;
    }

    public void setPaused(boolean paused) {
        this.paused = paused;
    }

    public boolean isGameOver() {
        return player.health <= 0f;
    }

    private float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }
}