// Projectile.java
package com.spaceinvaders.entities;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import com.spaceinvaders.core.Constants;

public class Projectile extends GameObject {
    private double velocity;
    private Color color;
    private boolean isPlayerBullet;
    
    public Projectile(double x, double y, double velocity, Color color, boolean isPlayerBullet) {
        super(x, y, Constants.BULLET_WIDTH, Constants.BULLET_HEIGHT);
        this.velocity = velocity;
        this.color = color;
        this.isPlayerBullet = isPlayerBullet;
    }
    
    @Override
    public void update(double deltaTime) {
        y += velocity * deltaTime;
    }
    
    @Override
    public void render(GraphicsContext gc) {
        gc.setFill(color);
        gc.fillRect(x, y, width, height);
    }
    
    public boolean isOffScreen() {
        return y < 0 || y > Constants.WINDOW_HEIGHT;
    }
    
    public boolean isPlayerBullet() { return isPlayerBullet; }
}
