// GameRenderer.java
package com.spaceinvaders.ui;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import com.spaceinvaders.core.Constants;

public class GameRenderer {
    
    public static void renderBackground(GraphicsContext gc) {
        // Fond noir avec étoiles
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, Constants.WINDOW_WIDTH, Constants.WINDOW_HEIGHT);
        
        // Étoiles animées (optionnel)
        renderStars(gc);
    }
    
    private static void renderStars(GraphicsContext gc) {
        gc.setFill(Color.rgb(255, 255, 255, 0.3));
        
        // Quelques étoiles fixes
        for (int i = 0; i < 30; i++) {
            double x = (i * 31 + 17) % Constants.WINDOW_WIDTH;
            double y = (i * 47 + 23) % Constants.WINDOW_HEIGHT;
            double size = 1 + (i % 3);
            gc.fillOval(x, y, size, size);
        }
    }
    
    public static void renderExplosion(GraphicsContext gc, double x, double y, int frame) {
        // Animation d'explosion simple
        double size = 10 + frame * 5;
        double opacity = 1.0 - (frame * 0.2);
        
        gc.setFill(new Color(1, 0.5, 0, opacity));
        gc.fillOval(x - size/2, y - size/2, size, size);
        
        gc.setFill(new Color(1, 1, 0, opacity * 0.5));
        gc.fillOval(x - size/3, y - size/3, size * 0.66, size * 0.66);
    }
    
    public static void renderLine(GraphicsContext gc, double y, Color color) {
        gc.setStroke(color);
        gc.setLineWidth(1);
        gc.strokeLine(0, y, Constants.WINDOW_WIDTH, y);
    }
}