// HUD.java (Head-Up Display)
package com.spaceinvaders.ui;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import com.spaceinvaders.core.GameManager;
import com.spaceinvaders.core.Constants;

public class HUD {
    private Font mainFont;
    private Font smallFont;
    
    public HUD() {
        mainFont = Font.font("Monospace", 18);
        smallFont = Font.font("Monospace", 14);
    }
    
    public void render(GraphicsContext gc) {
        GameManager gm = GameManager.getInstance();
        
        // Score
        gc.setFill(Color.WHITE);
        gc.setFont(mainFont);
        gc.setTextAlign(TextAlignment.LEFT);
        gc.fillText("SCORE: " + gm.getScore(), 10, 25);
        
        // Lives
        gc.fillText("LIVES: " + gm.getLives(), 10, 50);
        
        // Level
        gc.fillText("LEVEL: " + gm.getLevel(), 10, 75);
        
        // Instructions (en bas)
        gc.setFont(smallFont);
        gc.setFill(Color.GRAY);
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("← → Move  |  SPACE Shoot  |  P Pause", 
                   Constants.WINDOW_WIDTH / 2, Constants.WINDOW_HEIGHT - 10);
    }
    
    public void renderPowerUps(GraphicsContext gc, String powerUps) {
        if (!powerUps.isEmpty()) {
            gc.setFill(Color.YELLOW);
            gc.setFont(mainFont);
            gc.setTextAlign(TextAlignment.RIGHT);
            gc.fillText("ACTIVE: " + powerUps, Constants.WINDOW_WIDTH - 10, 25);
        }
    }
}