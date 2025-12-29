// PlayingState.java - VERSION COMPLÈTE AVEC SONS
package com.spaceinvaders.states;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import com.spaceinvaders.core.*;
import com.spaceinvaders.entities.*;
import com.spaceinvaders.composite.*;
import com.spaceinvaders.factories.*;
import com.spaceinvaders.effects.ParticleSystem;
import com.spaceinvaders.ui.SoundManager;
import com.spaceinvaders.utils.Logger;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import java.util.Random;

public class PlayingState implements GameState {
    private Player player;
    private AlienFormation alienFormation;
    private Boss boss;
    private List<Projectile> playerBullets;
    private List<Projectile> alienBullets;
    private List<PowerUp> powerUps;
    private List<AdvancedPowerUp> advancedPowerUps;
    private ParticleSystem particleSystem;
    private ScoreManager scoreManager;
    private LevelManager levelManager;
    private Random random;
    private double alienShootTimer;
    private double levelTransitionTimer;
    private boolean isLevelTransition;
    private String transitionMessage;
    private boolean shouldLoadNextLevel;
    
    @Override
    public void enter(GameManager context) {
        Logger.log("STATE", "Game: -> PLAYING");
        
        // Initialiser les managers
        levelManager = LevelManager.getInstance();
        scoreManager = ScoreManager.getInstance();
        particleSystem = new ParticleSystem();
        
        // Démarrer la musique de jeu
        SoundManager.getInstance().playMusic("gameplay");
        
        // Initialiser le joueur
        player = new Player(Constants.WINDOW_WIDTH / 2 - Constants.PLAYER_WIDTH / 2, 
                           Constants.WINDOW_HEIGHT - 80);
        
        // Créer les listes
        playerBullets = new ArrayList<>();
        alienBullets = new ArrayList<>();
        powerUps = new ArrayList<>();
        advancedPowerUps = new ArrayList<>();
        random = new Random();
        alienShootTimer = 0;
        
        isLevelTransition = false;
        shouldLoadNextLevel = false;
        
        // Charger le niveau actuel
        loadCurrentLevel();
    }
    
    // ✅ CORRECTION dans loadCurrentLevel()
private void loadCurrentLevel() {
    LevelConfig config = levelManager.getCurrentConfig();
    
    if (config.hasBoss) {
        // ✅ Niveau de BOSS
        spawnBoss();
        transitionMessage = "⚠️ BOSS INCOMING ⚠️";
    } else {
        // ✅ Niveau NORMAL avec aliens
        createAlienFormation(config);
        transitionMessage = "LEVEL " + levelManager.getCurrentLevel();
    }
    
    isLevelTransition = true;
    levelTransitionTimer = 2.0;
}

// ✅ CORRECTION dans createAlienFormation()
private void createAlienFormation(LevelConfig config) {
    // ✅ Ne créer la formation QUE si ce n'est PAS un niveau boss
    if (config.hasBoss) {
        return; // Pas d'aliens pour les niveaux boss
    }
    
    alienFormation = new AlienFormation();
    alienFormation.setSpeed(config.alienSpeed);
    
    switch (config.alienPattern) {
        case STANDARD:
            createStandardFormation(config);
            break;
        case V_SHAPE:
            createVFormation(config);
            break;
        case DIAMOND:
            createDiamondFormation(config);
            break;
        case WAVE:
            createWaveFormation(config);
            break;
        case BOSS:
            //  Pas de formation pour niveau boss
            break;
    }
}
    
    private void createStandardFormation(LevelConfig config) {
        for (int row = 0; row < config.alienRows; row++) {
            for (int col = 0; col < config.alienCols; col++) {
                double x = Constants.ALIEN_START_X + col * Constants.ALIEN_SPACING_X;
                double y = Constants.ALIEN_START_Y + row * Constants.ALIEN_SPACING_Y;
                Alien alien = AlienFactory.createAlien(row, x, y);
                alienFormation.add(alien);
            }
        }
    }
    
    private void createVFormation(LevelConfig config) {
        int centerCol = config.alienCols / 2;
        for (int row = 0; row < config.alienRows; row++) {
            int offset = row;
            for (int col = centerCol - offset; col <= centerCol + offset; col++) {
                if (col >= 0 && col < config.alienCols) {
                    double x = Constants.ALIEN_START_X + col * Constants.ALIEN_SPACING_X;
                    double y = Constants.ALIEN_START_Y + row * Constants.ALIEN_SPACING_Y;
                    Alien alien = AlienFactory.createAlien(row, x, y);
                    alienFormation.add(alien);
                }
            }
        }
    }
    
    private void createDiamondFormation(LevelConfig config) {
        int centerRow = config.alienRows / 2;
        int centerCol = config.alienCols / 2;
        
        for (int row = 0; row < config.alienRows; row++) {
            int offset = Math.abs(centerRow - row);
            int width = centerCol - offset;
            
            for (int col = centerCol - width; col <= centerCol + width; col++) {
                if (col >= 0 && col < config.alienCols) {
                    double x = Constants.ALIEN_START_X + col * Constants.ALIEN_SPACING_X;
                    double y = Constants.ALIEN_START_Y + row * Constants.ALIEN_SPACING_Y;
                    Alien alien = AlienFactory.createAlien(row % 3, x, y);
                    alienFormation.add(alien);
                }
            }
        }
    }
    
    private void createWaveFormation(LevelConfig config) {
        for (int row = 0; row < config.alienRows; row++) {
            for (int col = 0; col < config.alienCols; col++) {
                double waveOffset = Math.sin(col * 0.5) * 20;
                double x = Constants.ALIEN_START_X + col * Constants.ALIEN_SPACING_X;
                double y = Constants.ALIEN_START_Y + row * Constants.ALIEN_SPACING_Y + waveOffset;
                Alien alien = AlienFactory.createAlien(row, x, y);
                alienFormation.add(alien);
            }
        }
    }
    
    private void spawnBoss() {
    int level = levelManager.getCurrentLevel();
    Boss.BossType type;
    
    // ✅ Boss basé sur le numéro de niveau
    if (level == 5) {
        type = Boss.BossType.MOTHERSHIP;
    } else if (level == 10) {
        type = Boss.BossType.DESTROYER;
    } else if (level == 15) {
        type = Boss.BossType.DREADNOUGHT;
    } else {
        // ✅ Par défaut, alterner entre les types
        int bossIndex = (level / 5) % 3;
        type = switch (bossIndex) {
            case 0 -> Boss.BossType.MOTHERSHIP;
            case 1 -> Boss.BossType.DESTROYER;
            default -> Boss.BossType.DREADNOUGHT;
        };
    }
    
    boss = new Boss(Constants.WINDOW_WIDTH / 2 - 60, 50, type);
    
    // Son apparition boss
    SoundManager.getInstance().playSound(SoundManager.Sound.BOSS_APPEAR);
    
    Logger.log("BOSS", "Boss level started: " + type);
}
    
    @Override
    public void update(double deltaTime) {
        scoreManager.update(deltaTime);
        
        if (isLevelTransition) {
            levelTransitionTimer -= deltaTime;
            if (levelTransitionTimer <= 0) {
                isLevelTransition = false;
                
                if (shouldLoadNextLevel) {
                    shouldLoadNextLevel = false;
                    levelManager.nextLevel();
                    loadCurrentLevel();
                }
            }
            return;
        }
        
        handlePlayerMovement();
        player.update(deltaTime);
        particleSystem.update(deltaTime);
        
        if (boss != null && boss.isAlive()) {
            updateBossMode(deltaTime);
        } else {
            updateNormalMode(deltaTime);
        }
        
        updateProjectiles(deltaTime);
        updatePowerUps(deltaTime);
        updateAdvancedPowerUps(deltaTime);
        checkCollisions();
        checkLevelCompletion();
    }
    
    private void updateBossMode(double deltaTime) {
        boss.update(deltaTime);
        
        if (boss.canShoot()) {
            shootBossProjectiles();
        }
        
        if (boss.canSpecialAttack()) {
            executeBossSpecialAttack();
        }
    }
    
    private void updateNormalMode(double deltaTime) {
        if (alienFormation != null) {
            alienFormation.update(deltaTime);
            
            LevelConfig config = levelManager.getCurrentConfig();
            alienShootTimer += deltaTime;
            if (alienShootTimer >= config.alienShootFrequency) {
                Alien randomAlien = alienFormation.getRandomAliveAlien();
                if (randomAlien != null) {
                    // Son tir alien
                    SoundManager.getInstance().playSound(SoundManager.Sound.ALIEN_SHOOT);
                    
                    Projectile bullet = ProjectileFactory.createAlienBullet(
                        randomAlien.getX() + Constants.ALIEN_WIDTH / 2,
                        randomAlien.getY() + Constants.ALIEN_HEIGHT
                    );
                    alienBullets.add(bullet);
                }
                alienShootTimer = 0;
            }
            
            if (alienFormation.hasReachedBottom()) {
                GameManager.getInstance().setState(new GameOverState());
            }
        }
    }
    
    private void shootBossProjectiles() {
        Boss.BossType type = boss.getType();
        double bossX = boss.getX() + boss.getWidth() / 2;
        double bossY = boss.getY() + boss.getHeight();
        
        switch (type) {
            case MOTHERSHIP:
                for (int i = -1; i <= 1; i++) {
                    Projectile bullet = ProjectileFactory.createAlienBullet(
                        bossX + i * 30, bossY
                    );
                    alienBullets.add(bullet);
                }
                break;
            case DESTROYER:
                for (int i = 0; i < 5; i++) {
                    Projectile bullet = ProjectileFactory.createAlienBullet(
                        bossX + (i - 2) * 20, bossY
                    );
                    alienBullets.add(bullet);
                }
                break;
            case DREADNOUGHT:
                for (int i = 0; i < 7; i++) {
                    Projectile bullet = ProjectileFactory.createAlienBullet(
                        bossX + (i - 3) * 15, bossY
                    );
                    alienBullets.add(bullet);
                }
                break;
        }
    }
    
    private void executeBossSpecialAttack() {
        Boss.BossType type = boss.getType();
        Logger.log("BOSS", "Special attack: " + type);
        
        switch (type) {
            case MOTHERSHIP:
                spawnMiniAliens(3);
                break;
            case DESTROYER:
                spawnHomingMissile();
                break;
            case DREADNOUGHT:
                playerBullets.clear();
                particleSystem.createExplosion(
                    boss.getX() + boss.getWidth() / 2,
                    boss.getY() + boss.getHeight() / 2,
                    ParticleSystem.ExplosionType.LARGE
                );
                break;
        }
    }
    
    private void spawnMiniAliens(int count) {
        if (alienFormation == null) {
            alienFormation = new AlienFormation();
        }
        
        for (int i = 0; i < count; i++) {
            double x = boss.getX() + (i * 40);
            double y = boss.getY() + boss.getHeight() + 20;
            Alien alien = AlienFactory.createAlien(2, x, y);
            alienFormation.add(alien);
        }
    }
    
    private void spawnHomingMissile() {
        Projectile missile = ProjectileFactory.createAlienBullet(
            boss.getX() + boss.getWidth() / 2,
            boss.getY() + boss.getHeight()
        );
        alienBullets.add(missile);
    }
    // PlayingState.java - PARTIE 2/2 (Collisions, Render, Input)

    private void handlePlayerMovement() {
        GameManager gm = GameManager.getInstance();
        if (gm.isKeyPressed(KeyCode.LEFT)) {
            player.moveLeft();
        } else if (gm.isKeyPressed(KeyCode.RIGHT)) {
            player.moveRight();
        } else {
            player.stopMoving();
        }
    }
    
    private void updateProjectiles(double deltaTime) {
        Iterator<Projectile> pIt = playerBullets.iterator();
        while (pIt.hasNext()) {
            Projectile bullet = pIt.next();
            bullet.update(deltaTime);
            if (bullet.isOffScreen()) {
                pIt.remove();
            }
        }
        
        Iterator<Projectile> aIt = alienBullets.iterator();
        while (aIt.hasNext()) {
            Projectile bullet = aIt.next();
            bullet.update(deltaTime);
            if (bullet.isOffScreen()) {
                aIt.remove();
            }
        }
    }
    
    private void updatePowerUps(double deltaTime) {
        Iterator<PowerUp> it = powerUps.iterator();
        while (it.hasNext()) {
            PowerUp powerUp = it.next();
            powerUp.update(deltaTime);
            if (powerUp.isOffScreen()) {
                it.remove();
            }
        }
    }
    
    private void updateAdvancedPowerUps(double deltaTime) {
        Iterator<AdvancedPowerUp> it = advancedPowerUps.iterator();
        while (it.hasNext()) {
            AdvancedPowerUp powerUp = it.next();
            powerUp.update(deltaTime);
            if (powerUp.isOffScreen()) {
                it.remove();
            }
        }
    }
    
    private void checkCollisions() {
        // Bullets du joueur vs Boss
        if (boss != null && boss.isAlive()) {
            Iterator<Projectile> bulletIt = playerBullets.iterator();
            while (bulletIt.hasNext()) {
                Projectile bullet = bulletIt.next();
                if (boss.checkCollision(bullet)) {
                    boss.takeDamage(1);
                    bulletIt.remove();
                    scoreManager.addKill(10);
                    
                    // Son impact sur boss
                    SoundManager.getInstance().playSound(SoundManager.Sound.EXPLOSION_SMALL);
                    
                    particleSystem.createExplosion(
                        bullet.getX(), bullet.getY(),
                        ParticleSystem.ExplosionType.SMALL
                    );
                    
                    if (!boss.isAlive()) {
                        scoreManager.addKill(boss.getPoints());
                        
                        // Son explosion boss
                        SoundManager.getInstance().playSound(SoundManager.Sound.EXPLOSION_LARGE);
                        
                        particleSystem.createExplosion(
                            boss.getX() + boss.getWidth() / 2,
                            boss.getY() + boss.getHeight() / 2,
                            ParticleSystem.ExplosionType.LARGE
                        );
                        spawnBossReward();
                    }
                }
            }
        }
        
        // Bullets du joueur vs Aliens
        if (alienFormation != null) {
            Iterator<Projectile> bulletIt = playerBullets.iterator();
            while (bulletIt.hasNext()) {
                Projectile bullet = bulletIt.next();
                Alien hitAlien = alienFormation.checkCollision(bullet);
                if (hitAlien != null) {
                    scoreManager.addKill(hitAlien.getPoints());
                    alienFormation.remove(hitAlien);
                    bulletIt.remove();
                    
                    // Son explosion alien
                    SoundManager.getInstance().playSound(SoundManager.Sound.EXPLOSION_MEDIUM);
                    
                    particleSystem.createExplosion(
                        hitAlien.getX(), hitAlien.getY(),
                        ParticleSystem.ExplosionType.MEDIUM
                    );
                    
                    LevelConfig config = levelManager.getCurrentConfig();
                    if (random.nextDouble() < config.powerUpChance) {
                        spawnRandomPowerUp(hitAlien.getX(), hitAlien.getY());
                    }
                }
            }
        }
        
        // Bullets des aliens vs Joueur
        Iterator<Projectile> alienBulletIt = alienBullets.iterator();
        while (alienBulletIt.hasNext()) {
            Projectile bullet = alienBulletIt.next();
            if (player.checkCollision(bullet)) {
                if (!player.hasShield()) {
                    // Son perte de vie
                    SoundManager.getInstance().playSound(SoundManager.Sound.LIFE_LOST);
                    
                    GameManager.getInstance().loseLife();
                    particleSystem.createExplosion(
                        player.getX(), player.getY(),
                        ParticleSystem.ExplosionType.LARGE
                    );
                    alienBulletIt.remove();
                } else {
                    // Son bouclier touché
                    SoundManager.getInstance().playSound(SoundManager.Sound.SHIELD_HIT);
                    alienBulletIt.remove();
                }
            }
        }
        
        checkPowerUpCollisions();
    }
    
    private void checkPowerUpCollisions() {
        Iterator<PowerUp> powerUpIt = powerUps.iterator();
        while (powerUpIt.hasNext()) {
            PowerUp powerUp = powerUpIt.next();
            if (player.checkCollision(powerUp)) {
                player.applyPowerUp(powerUp);
                scoreManager.addKill(Constants.SCORE_POWERUP);
                
                // Son collecte power-up
                SoundManager.getInstance().playSound(SoundManager.Sound.POWERUP_COLLECT);
                
                particleSystem.createExplosion(
                    powerUp.getX(), powerUp.getY(),
                    ParticleSystem.ExplosionType.POWER_UP
                );
                powerUpIt.remove();
            }
        }
        
        Iterator<AdvancedPowerUp> advPowerUpIt = advancedPowerUps.iterator();
        while (advPowerUpIt.hasNext()) {
            AdvancedPowerUp powerUp = advPowerUpIt.next();
            if (player.checkCollision(powerUp)) {
                applyAdvancedPowerUp(powerUp);
                scoreManager.addKill(Constants.SCORE_POWERUP * 2);
                
                // Son collecte power-up avancé
                SoundManager.getInstance().playSound(SoundManager.Sound.POWERUP_COLLECT);
                
                particleSystem.createExplosion(
                    powerUp.getX(), powerUp.getY(),
                    ParticleSystem.ExplosionType.POWER_UP
                );
                advPowerUpIt.remove();
            }
        }
    }
    
    private void applyAdvancedPowerUp(AdvancedPowerUp powerUp) {
        switch (powerUp.getAdvancedType()) {
            case TIME_SLOW:
                Logger.log("POWERUP", "Time slow activated!");
                break;
            case NUKE:
                if (alienFormation != null) {
                    for (Alien alien : alienFormation.getAllAliens()) {
                        scoreManager.addKill(alien.getPoints());
                        particleSystem.createExplosion(
                            alien.getX(), alien.getY(),
                            ParticleSystem.ExplosionType.LARGE
                        );
                    }
                    alienFormation.getAllAliens().clear();
                }
                Logger.log("POWERUP", "NUKE activated!");
                break;
            case LIFE_UP:
                Logger.log("POWERUP", "Extra life!");
                break;
            case INVINCIBILITY:
                Logger.log("POWERUP", "Invincibility activated!");
                break;
            case MULTI_SHOT:
                Logger.log("POWERUP", "Multi-shot activated!");
                break;
            case MAGNET:
                Logger.log("POWERUP", "Magnet activated!");
                break;
        }
    }
    
    private void spawnRandomPowerUp(double x, double y) {
        if (random.nextDouble() < 0.3) {
            AdvancedPowerUp.AdvancedType[] types = AdvancedPowerUp.AdvancedType.values();
            AdvancedPowerUp.AdvancedType type = types[random.nextInt(types.length)];
            advancedPowerUps.add(new AdvancedPowerUp(x, y, type));
        } else {
            powerUps.add(PowerUpFactory.createRandomPowerUp(x, y));
        }
    }
    
    private void spawnBossReward() {
        double bossX = boss.getX() + boss.getWidth() / 2;
        double bossY = boss.getY() + boss.getHeight() / 2;
        
        for (int i = 0; i < 3; i++) {
            double offsetX = (i - 1) * 40;
            advancedPowerUps.add(new AdvancedPowerUp(
                bossX + offsetX, bossY,
                AdvancedPowerUp.AdvancedType.values()[random.nextInt(6)]
            ));
        }
    }
    
    private void checkLevelCompletion() {
    boolean levelComplete = false;
    String completionReason = "";
    
    // ✅ Vérifier si boss vaincu
    if (boss != null && !boss.isAlive()) {
        levelComplete = true;
        completionReason = "Boss defeated!";
    } 
    // ✅ Vérifier si tous les aliens sont détruits (seulement si pas de boss)
    else if (boss == null && alienFormation != null && alienFormation.getAlienCount() == 0) {
        levelComplete = true;
        completionReason = "All aliens destroyed!";
    }
    
    if (levelComplete && !isLevelTransition) {
        Logger.log("LEVEL", completionReason + " Level " + levelManager.getCurrentLevel() + " complete!");
        
        // Son niveau terminé
        SoundManager.getInstance().playSound(SoundManager.Sound.LEVEL_COMPLETE);
        
        isLevelTransition = true;
        levelTransitionTimer = 3.0;
        transitionMessage = "✨ LEVEL " + levelManager.getCurrentLevel() + " COMPLETE! ✨";
        shouldLoadNextLevel = true;
        
        // ✅ Nettoyer TOUT
        alienBullets.clear();
        powerUps.clear();
        advancedPowerUps.clear();
        boss = null;
        if (alienFormation != null) {
            alienFormation.clear();
            alienFormation = null; // ✅ IMPORTANT: mettre à null
        }
    }
}
    
    @Override
    public void render(GraphicsContext gc) {
        LevelConfig config = levelManager.getCurrentConfig();
        gc.setFill(Color.web(config.backgroundColor));
        gc.fillRect(0, 0, Constants.WINDOW_WIDTH, Constants.WINDOW_HEIGHT);
        
        renderStars(gc);
        
        if (isLevelTransition) {
            renderLevelTransition(gc);
            return;
        }
        
        particleSystem.render(gc);
        player.render(gc);
        
        if (boss != null && boss.isAlive()) {
            boss.render(gc);
        }
        
        if (alienFormation != null) {
            alienFormation.render(gc);
        }
        
        for (Projectile bullet : playerBullets) {
            bullet.render(gc);
        }
        for (Projectile bullet : alienBullets) {
            bullet.render(gc);
        }
        for (PowerUp powerUp : powerUps) {
            powerUp.render(gc);
        }
        for (AdvancedPowerUp powerUp : advancedPowerUps) {
            powerUp.render(gc);
        }
        
        renderAdvancedHUD(gc);
    }
    
    private void renderStars(GraphicsContext gc) {
        gc.setFill(Color.rgb(255, 255, 255, 0.5));
        for (int i = 0; i < 50; i++) {
            double x = (i * 31 + 17) % Constants.WINDOW_WIDTH;
            double y = (i * 47 + 23) % Constants.WINDOW_HEIGHT;
            gc.fillOval(x, y, 2, 2);
        }
    }
    
    private void renderLevelTransition(GraphicsContext gc) {
        gc.setFill(new Color(0, 0, 0, 0.8));
        gc.fillRect(0, 0, Constants.WINDOW_WIDTH, Constants.WINDOW_HEIGHT);
        
        double pulse = Math.sin(System.currentTimeMillis() / 200.0) * 0.1 + 0.9;
        gc.setGlobalAlpha(pulse);
        
        gc.setFill(Color.YELLOW);
        gc.setFont(Font.font("Monospace", 40));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText(transitionMessage, 
                   Constants.WINDOW_WIDTH / 2, 
                   Constants.WINDOW_HEIGHT / 2 - 50);
        
        gc.setGlobalAlpha(1.0);
        
        LevelConfig nextConfig = levelManager.getCurrentConfig();
        gc.setFont(Font.font("Monospace", 20));
        gc.setFill(Color.WHITE);
        
        if (shouldLoadNextLevel) {
            int nextLevelNumber = levelManager.getCurrentLevel() + 1;
            gc.fillText("Next Level: " + nextLevelNumber,
                       Constants.WINDOW_WIDTH / 2,
                       Constants.WINDOW_HEIGHT / 2);
        } else {
            gc.fillText("Get Ready!",
                       Constants.WINDOW_WIDTH / 2,
                       Constants.WINDOW_HEIGHT / 2);
        }
        
        gc.setFont(Font.font("Monospace", 18));
        gc.setFill(Color.YELLOW);
        gc.fillText("Starting in " + (int) (levelTransitionTimer + 1) + "...",
                   Constants.WINDOW_WIDTH / 2,
                   Constants.WINDOW_HEIGHT / 2 + 100);
        
        gc.setFont(Font.font("Monospace", 16));
        gc.setFill(Color.LIGHTGRAY);
        gc.fillText("Current Score: " + scoreManager.getScore(),
                   Constants.WINDOW_WIDTH / 2,
                   Constants.WINDOW_HEIGHT - 50);
    }
    
    private void renderAdvancedHUD(GraphicsContext gc) {
        GameManager gm = GameManager.getInstance();
        
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font("Monospace", 18));
        gc.setTextAlign(TextAlignment.LEFT);
        gc.fillText("SCORE: " + scoreManager.getScore(), 10, 25);
        
        if (scoreManager.getCombo() > 1) {
            gc.setFill(Color.YELLOW);
            gc.fillText("COMBO x" + scoreManager.getCombo() + 
                       " (x" + String.format("%.1f", scoreManager.getMultiplier()) + ")", 
                       10, 50);
        }
        
        gc.setFill(Color.WHITE);
        gc.fillText("LIVES: " + gm.getLives(), 10, 75);
        gc.fillText("LEVEL: " + levelManager.getCurrentLevel(), 10, 100);
        
        String powerUpsStr = player.getActivePowerUps();
        if (!powerUpsStr.isEmpty()) {
            gc.setFill(Color.CYAN);
            gc.setTextAlign(TextAlignment.RIGHT);
            gc.fillText("ACTIVE: " + powerUpsStr, Constants.WINDOW_WIDTH - 10, 25);
        }
        
        if (boss != null && boss.isAlive()) {
            renderBossWarning(gc);
        }
    }
    
    private void renderBossWarning(GraphicsContext gc) {
        gc.setFill(Color.RED);
        gc.setFont(Font.font("Monospace", 16));
        gc.setTextAlign(TextAlignment.CENTER);
        
        if (System.currentTimeMillis() % 1000 < 500) {
            gc.fillText("⚠️ BOSS BATTLE ⚠️", 
                       Constants.WINDOW_WIDTH / 2, 30);
        }
    }
    
    @Override
    public void handleInput(KeyCode key) {
        if (key == KeyCode.SPACE) {
            Projectile bullet = player.shoot();
            if (bullet != null) {
                // Son du tir joueur
                SoundManager.getInstance().playSound(SoundManager.Sound.PLAYER_SHOOT);
                
                playerBullets.add(bullet);
                
                if (player.hasDoubleShot()) {
                    playerBullets.add(ProjectileFactory.createPlayerBullet(
                        player.getX() + 10, player.getY()
                    ));
                    playerBullets.add(ProjectileFactory.createPlayerBullet(
                        player.getX() + 30, player.getY()
                    ));
                }
            }
        } else if (key == KeyCode.P) {
            GameManager.getInstance().setState(new PausedState(this));
        }
    }
    
    @Override
    public void exit(GameManager context) {
        // Stopper la musique en quittant
        SoundManager.getInstance().stopMusic();
    }
}