// GameLoop.java
package com.spaceinvaders.core;

import javafx.animation.AnimationTimer;
import javafx.scene.canvas.GraphicsContext;

public class GameLoop extends AnimationTimer {
    private GraphicsContext gc;
    private long lastUpdate = 0;
    private int frameCount = 0;
    private double fpsTimer = 0;
    
    public GameLoop(GraphicsContext gc) {
        this.gc = gc;
    }
    
    @Override
    public void handle(long now) {
        if (lastUpdate == 0) {
            lastUpdate = now;
            return;
        }
        
        // Calculer delta time en secondes
        double deltaTime = (now - lastUpdate) / 1_000_000_000.0;
        lastUpdate = now;
        
        // Limiter le delta pour éviter les gros sauts
        if (deltaTime > 0.05) {
            deltaTime = 0.05;
        }
        
        // Update
        GameManager.getInstance().update(deltaTime);
        
        // Render
        gc.clearRect(0, 0, Constants.WINDOW_WIDTH, Constants.WINDOW_HEIGHT);
        GameManager.getInstance().render(gc);
        
        // FPS counter (optionnel)
        frameCount++;
        fpsTimer += deltaTime;
        if (fpsTimer >= 1.0) {
            // System.out.println("FPS: " + frameCount);
            frameCount = 0;
            fpsTimer = 0;
        }
    }
}
