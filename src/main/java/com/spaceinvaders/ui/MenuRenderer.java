// MenuRenderer.java
package com.spaceinvaders.ui;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import com.spaceinvaders.core.Constants;

public class MenuRenderer {
    
    public static void renderTitle(GraphicsContext gc, String title, Color color, double y) {
        gc.setFill(color);
        gc.setFont(Font.font("Monospace", 50));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText(title, Constants.WINDOW_WIDTH / 2, y);
    }
    
    public static void renderText(GraphicsContext gc, String text, double y) {
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font("Monospace", 18));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText(text, Constants.WINDOW_WIDTH / 2, y);
    }
    
    public static void renderSmallText(GraphicsContext gc, String text, Color color, double y) {
        gc.setFill(color);
        gc.setFont(Font.font("Monospace", 14));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText(text, Constants.WINDOW_WIDTH / 2, y);
    }
    
    public static void renderBackground(GraphicsContext gc) {
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, Constants.WINDOW_WIDTH, Constants.WINDOW_HEIGHT);
        
        // Étoiles décoratives
        gc.setFill(Color.WHITE);
        for (int i = 0; i < 50; i++) {
            double x = Math.random() * Constants.WINDOW_WIDTH;
            double y = Math.random() * Constants.WINDOW_HEIGHT;
            gc.fillOval(x, y, 2, 2);
        }
    }
    
    public static void renderOverlay(GraphicsContext gc, double opacity) {
        gc.setFill(new Color(0, 0, 0, opacity));
        gc.fillRect(0, 0, Constants.WINDOW_WIDTH, Constants.WINDOW_HEIGHT);
    }
}