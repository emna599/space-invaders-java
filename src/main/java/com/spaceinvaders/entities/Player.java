// Player.java
package com.spaceinvaders.entities;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import com.spaceinvaders.core.Constants;
import com.spaceinvaders.factories.ProjectileFactory;
import com.spaceinvaders.decorators.*;
import com.spaceinvaders.utils.Logger;

public class Player extends GameObject {
    private double speed;
    private boolean movingLeft;
    private boolean movingRight;
    private double shootCooldown;
    
    // Power-ups actifs
    private boolean hasShield;
    private double shieldTimer;
    private boolean hasDoubleShot;
    private double doubleShotTimer;
    private boolean hasSpeedBoost;
    private double speedBoostTimer;
    
    public Player(double x, double y) {
        super(x, y, Constants.PLAYER_WIDTH, Constants.PLAYER_HEIGHT);
        this.speed = Constants.PLAYER_SPEED;
        this.shootCooldown = 0;
        resetPowerUps();
    }
    
    private void resetPowerUps() {
        hasShield = false;
        hasDoubleShot = false;
        hasSpeedBoost = false;
        shieldTimer = 0;
        doubleShotTimer = 0;
        speedBoostTimer = 0;
    }
    
    @Override
    public void update(double deltaTime) {
        // Déplacement
        double currentSpeed = hasSpeedBoost ? speed * 1.5 : speed;
        
        if (movingLeft) {
            x -= currentSpeed * deltaTime;
        }
        if (movingRight) {
            x += currentSpeed * deltaTime;
        }
        
        // Limites de l'écran
        if (x < 0) x = 0;
        if (x > Constants.WINDOW_WIDTH - width) {
            x = Constants.WINDOW_WIDTH - width;
        }
        
        // Cooldown du tir
        if (shootCooldown > 0) {
            shootCooldown -= deltaTime;
        }
        
        // Timers des power-ups
        updatePowerUpTimers(deltaTime);
    }
    
    private void updatePowerUpTimers(double deltaTime) {
        if (hasShield) {
            shieldTimer -= deltaTime;
            if (shieldTimer <= 0) {
                hasShield = false;
                Logger.log("DECORATOR", "Shield removed from Player");
            }
        }
        
        if (hasDoubleShot) {
            doubleShotTimer -= deltaTime;
            if (doubleShotTimer <= 0) {
                hasDoubleShot = false;
                Logger.log("DECORATOR", "DoubleShot removed from Player");
            }
        }
        
        if (hasSpeedBoost) {
            speedBoostTimer -= deltaTime;
            if (speedBoostTimer <= 0) {
                hasSpeedBoost = false;
                Logger.log("DECORATOR", "SpeedBoost removed from Player");
            }
        }
    }
    
    @Override
    public void render(GraphicsContext gc) {
        // Vaisseau
        if (hasShield) {
            // Dessiner le bouclier
            gc.setStroke(Color.CYAN);
            gc.setLineWidth(3);
            gc.strokeOval(x - 5, y - 5, width + 10, height + 10);
        }
        
        // Corps du vaisseau
        gc.setFill(hasSpeedBoost ? Color.YELLOW : Color.LIME);
        gc.fillPolygon(
            new double[]{x + width/2, x, x + width},
            new double[]{y, y + height, y + height},
            3
        );
        
        // Canon
        gc.setFill(Color.WHITE);
        gc.fillRect(x + width/2 - 2, y, 4, 10);
    }
    
    public Projectile shoot() {
        if (shootCooldown <= 0) {
            shootCooldown = Constants.SHOOT_COOLDOWN;
            
            if (hasDoubleShot) {
                // Retourner seulement une bullet, l'autre sera créée dans PlayingState
                Logger.log("GAME", "Player shot (Double)");
                return ProjectileFactory.createPlayerBullet(x + width/2, y);
            } else {
                Logger.log("GAME", "Player shot");
                return ProjectileFactory.createPlayerBullet(x + width/2, y);
            }
        }
        return null;
    }
    
    public void applyPowerUp(PowerUp powerUp) {
        switch (powerUp.getType()) {
            case SHIELD:
                hasShield = true;
                shieldTimer = Constants.SHIELD_DURATION;
                Logger.log("DECORATOR", "ShieldDecorator applied to Player");
                break;
            case DOUBLE_SHOT:
                hasDoubleShot = true;
                doubleShotTimer = 8.0;
                Logger.log("DECORATOR", "DoubleShotDecorator applied to Player");
                break;
            case SPEED_BOOST:
                hasSpeedBoost = true;
                speedBoostTimer = Constants.SPEED_BOOST_DURATION;
                Logger.log("DECORATOR", "SpeedBoostDecorator applied to Player");
                break;
            case RAPID_FIRE:
                shootCooldown = 0;
                Logger.log("DECORATOR", "RapidFireDecorator applied to Player");
                break;
        }
    }
    
    public String getActivePowerUps() {
        StringBuilder sb = new StringBuilder();
        if (hasShield) sb.append("🛡️ ");
        if (hasDoubleShot) sb.append("🔫 ");
        if (hasSpeedBoost) sb.append("⚡ ");
        return sb.toString();
    }
    
    public void moveLeft() { movingLeft = true; }
    public void moveRight() { movingRight = true; }
    public void stopMoving() { 
        movingLeft = false; 
        movingRight = false; 
    }
    
    public boolean hasShield() { return hasShield; }
    public boolean hasDoubleShot() { return hasDoubleShot; }
}