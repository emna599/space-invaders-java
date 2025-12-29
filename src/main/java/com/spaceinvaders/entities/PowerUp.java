// PowerUp.java
package com.spaceinvaders.entities;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import com.spaceinvaders.core.Constants;

public class PowerUp extends GameObject {
    
    public enum PowerUpType {
        SHIELD,
        DOUBLE_SHOT,
        SPEED_BOOST,
        RAPID_FIRE
    }
    
    private PowerUpType type;
    private Color color;
    private String symbol;
    
    public PowerUp(double x, double y, PowerUpType type) {
        super(x, y, Constants.POWERUP_WIDTH, Constants.POWERUP_HEIGHT);
        this.type = type;
        
        switch (type) {
            case SHIELD:
                this.color = Color.CYAN;
                this.symbol = "🛡️";
                break;
            case DOUBLE_SHOT:
                this.color = Color.ORANGE;
                this.symbol = "🔫";
                break;
            case SPEED_BOOST:
                this.color = Color.YELLOW;
                this.symbol = "⚡";
                break;
            case RAPID_FIRE:
                this.color = Color.RED;
                this.symbol = "🔥";
                break;
        }
    }
    
    @Override
    public void update(double deltaTime) {
        y += Constants.POWERUP_SPEED * deltaTime;
    }
    
    @Override
    public void render(GraphicsContext gc) {
        // Fond
        gc.setFill(color);
        gc.fillOval(x, y, width, height);
        
        // Bordure
        gc.setStroke(Color.WHITE);
        gc.setLineWidth(2);
        gc.strokeOval(x, y, width, height);
        
        // Symbole (version simple, les emojis ne s'affichent pas toujours bien)
        gc.setFill(Color.WHITE);
        gc.fillRect(x + width/3, y + height/3, width/3, height/3);
    }
    
    public boolean isOffScreen() {
        return y > Constants.WINDOW_HEIGHT;
    }
    
    public PowerUpType getType() { return type; }
}
