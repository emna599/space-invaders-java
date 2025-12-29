// Boss.java - STRATEGY PATTERN pour les comportements
package com.spaceinvaders.entities;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import com.spaceinvaders.core.Constants;
import com.spaceinvaders.utils.Logger;

public class Boss extends GameObject {
    private int maxHealth;
    private int currentHealth;
    private BossType type;
    private BossStrategy strategy;
    private double moveSpeed;
    private int direction;
    private double shootTimer;
    private double specialAttackTimer;
    
    public enum BossType {
        MOTHERSHIP,      // Vaisseau mère - Niveau 5
        DESTROYER,       // Destructeur - Niveau 10
        DREADNOUGHT     // Cuirassé - Niveau 15
    }
    
    public Boss(double x, double y, BossType type) {
        super(x, y, 120, 80);
        this.type = type;
        this.maxHealth = getBossHealth(type);
        this.currentHealth = maxHealth;
        this.moveSpeed = 50;
        this.direction = 1;
        this.shootTimer = 0;
        this.specialAttackTimer = 0;
        
        // STRATEGY PATTERN - Comportement selon le type
        this.strategy = createStrategy(type);
        
        Logger.log("BOSS", "Boss spawned: " + type + " with " + maxHealth + " HP");
    }
    
    private int getBossHealth(BossType type) {
        return switch (type) {
            case MOTHERSHIP -> 50;
            case DESTROYER -> 100;
            case DREADNOUGHT -> 150;
        };
    }
    
    private BossStrategy createStrategy(BossType type) {
        return switch (type) {
            case MOTHERSHIP -> new MothershipStrategy();
            case DESTROYER -> new DestroyerStrategy();
            case DREADNOUGHT -> new DreadnoughtStrategy();
        };
    }
    
    @Override
    public void update(double deltaTime) {
        // Mouvement horizontal
        x += moveSpeed * direction * deltaTime;
        
        // Changement de direction aux bords
        if (x <= 0 || x >= Constants.WINDOW_WIDTH - width) {
            direction *= -1;
        }
        
        // Déléguer le comportement à la stratégie
        strategy.update(this, deltaTime);
        
        shootTimer += deltaTime;
        specialAttackTimer += deltaTime;
    }
    
    @Override
    public void render(GraphicsContext gc) {
        // Corps du boss
        Color bossColor = getBossColor();
        gc.setFill(bossColor);
        
        switch (type) {
            case MOTHERSHIP -> renderMothership(gc);
            case DESTROYER -> renderDestroyer(gc);
            case DREADNOUGHT -> renderDreadnought(gc);
        }
        
        // Barre de vie
        renderHealthBar(gc);
    }
    
    private Color getBossColor() {
        return switch (type) {
            case MOTHERSHIP -> Color.PURPLE;
            case DESTROYER -> Color.RED;
            case DREADNOUGHT -> Color.DARKRED;
        };
    }
    
    private void renderMothership(GraphicsContext gc) {
        // Corps principal (soucoupe)
        gc.fillOval(x, y + 20, width, 40);
        // Dôme
        gc.fillOval(x + 30, y, 60, 30);
        // Lumières
        gc.setFill(Color.CYAN);
        for (int i = 0; i < 5; i++) {
            gc.fillOval(x + 20 + i * 20, y + 40, 8, 8);
        }
    }
    
    private void renderDestroyer(GraphicsContext gc) {
        // Corps anguleux
        gc.fillPolygon(
            new double[]{x, x + width/2, x + width, x + width, x},
            new double[]{y + 40, y, y + 40, y + height, y + height},
            5
        );
        // Canons
        gc.setFill(Color.ORANGE);
        gc.fillRect(x + 20, y + 60, 15, 20);
        gc.fillRect(x + width - 35, y + 60, 15, 20);
    }
    
    private void renderDreadnought(GraphicsContext gc) {
        // Corps massif
        gc.fillRect(x, y + 10, width, 60);
        // Tour de commande
        gc.fillRect(x + width/2 - 20, y, 40, 30);
        // Réacteurs
        gc.setFill(Color.YELLOW);
        gc.fillRect(x + 10, y + 70, 20, 10);
        gc.fillRect(x + width - 30, y + 70, 20, 10);
    }
    
    private void renderHealthBar(GraphicsContext gc) {
        double barWidth = 100;
        double barHeight = 8;
        double barX = x + (width - barWidth) / 2;
        double barY = y - 15;
        
        // Fond de la barre
        gc.setFill(Color.DARKRED);
        gc.fillRect(barX, barY, barWidth, barHeight);
        
        // Vie restante
        double healthPercent = (double) currentHealth / maxHealth;
        Color healthColor = healthPercent > 0.5 ? Color.LIME : 
                           healthPercent > 0.25 ? Color.YELLOW : Color.RED;
        gc.setFill(healthColor);
        gc.fillRect(barX, barY, barWidth * healthPercent, barHeight);
        
        // Bordure
        gc.setStroke(Color.WHITE);
        gc.setLineWidth(1);
        gc.strokeRect(barX, barY, barWidth, barHeight);
    }
    
    public void takeDamage(int damage) {
        currentHealth -= damage;
        Logger.log("BOSS", "Boss took " + damage + " damage. HP: " + currentHealth + "/" + maxHealth);
        
        if (currentHealth <= 0) {
            alive = false;
            Logger.log("BOSS", "Boss defeated!");
        }
    }
    
    public boolean canShoot() {
        if (shootTimer >= 0.5) {
            shootTimer = 0;
            return true;
        }
        return false;
    }
    
    public boolean canSpecialAttack() {
        if (specialAttackTimer >= 3.0) {
            specialAttackTimer = 0;
            return true;
        }
        return false;
    }
    
    public int getPoints() {
        return switch (type) {
            case MOTHERSHIP -> 1000;
            case DESTROYER -> 2000;
            case DREADNOUGHT -> 3000;
        };
    }
    
    // Getters
    public BossType getType() { return type; }
    public int getCurrentHealth() { return currentHealth; }
    public int getMaxHealth() { return maxHealth; }
}