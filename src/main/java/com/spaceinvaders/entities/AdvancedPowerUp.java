// AdvancedPowerUp.java
package com.spaceinvaders.entities;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import com.spaceinvaders.core.Constants;
import com.spaceinvaders.utils.Logger;

public class AdvancedPowerUp extends PowerUp {
    
    public enum AdvancedType {
        TIME_SLOW,      // Ralentit le temps
        NUKE,           // Détruit tous les ennemis à l'écran
        LIFE_UP,        // Vie supplémentaire
        INVINCIBILITY,  // Invincibilité temporaire
        MULTI_SHOT,     // Tir en éventail (5 directions)
        MAGNET          // Attire les power-ups
    }
    
    private AdvancedType advancedType;
    
    public AdvancedPowerUp(double x, double y, AdvancedType type) {
        super(x, y, mapToBasicType(type));
        this.advancedType = type;
    }
    
    private static PowerUpType mapToBasicType(AdvancedType type) {
        // Juste pour la compatibilité
        return PowerUpType.SHIELD;
    }
    
    @Override
    public void render(GraphicsContext gc) {
        // Effet de pulsation
        double pulse = Math.sin(System.currentTimeMillis() / 200.0) * 5;
        
        // Couleur selon le type
        Color color = getAdvancedColor();
        
        // Aura
        gc.setFill(new Color(color.getRed(), color.getGreen(), color.getBlue(), 0.3));
        gc.fillOval(x - pulse, y - pulse, width + pulse * 2, height + pulse * 2);
        
        // Corps
        gc.setFill(color);
        gc.fillOval(x, y, width, height);
        
        // Symbole
        gc.setFill(Color.WHITE);
        renderSymbol(gc);
        
        // Bordure brillante
        gc.setStroke(Color.YELLOW);
        gc.setLineWidth(2);
        gc.strokeOval(x, y, width, height);
    }
    
    private Color getAdvancedColor() {
        return switch (advancedType) {
            case TIME_SLOW -> Color.LIGHTBLUE;
            case NUKE -> Color.ORANGE;
            case LIFE_UP -> Color.PINK;
            case INVINCIBILITY -> Color.GOLD;
            case MULTI_SHOT -> Color.PURPLE;
            case MAGNET -> Color.SILVER;
        };
    }
    
    private void renderSymbol(GraphicsContext gc) {
        double cx = x + width / 2;
        double cy = y + height / 2;
        
        switch (advancedType) {
            case TIME_SLOW:
                // Horloge
                gc.strokeOval(cx - 8, cy - 8, 16, 16);
                gc.strokeLine(cx, cy, cx, cy - 6);
                gc.strokeLine(cx, cy, cx + 4, cy);
                break;
            case NUKE:
                // Explosion
                gc.fillOval(cx - 5, cy - 5, 10, 10);
                for (int i = 0; i < 8; i++) {
                    double angle = i * Math.PI / 4;
                    double x1 = cx + Math.cos(angle) * 5;
                    double y1 = cy + Math.sin(angle) * 5;
                    double x2 = cx + Math.cos(angle) * 10;
                    double y2 = cy + Math.sin(angle) * 10;
                    gc.strokeLine(x1, y1, x2, y2);
                }
                break;
            case LIFE_UP:
                // Coeur
                gc.fillOval(cx - 8, cy - 5, 6, 6);
                gc.fillOval(cx + 2, cy - 5, 6, 6);
                gc.fillPolygon(
                    new double[]{cx - 8, cx, cx + 8},
                    new double[]{cy, cy + 8, cy},
                    3
                );
                break;
            case INVINCIBILITY:
                // Étoile
                double[] xPoints = new double[10];
                double[] yPoints = new double[10];
                for (int i = 0; i < 10; i++) {
                    double angle = i * Math.PI / 5 - Math.PI / 2;
                    double radius = (i % 2 == 0) ? 8 : 4;
                    xPoints[i] = cx + Math.cos(angle) * radius;
                    yPoints[i] = cy + Math.sin(angle) * radius;
                }
                gc.fillPolygon(xPoints, yPoints, 10);
                break;
            case MULTI_SHOT:
                // Flèches multiples
                for (int i = -1; i <= 1; i++) {
                    gc.strokeLine(cx + i * 5, cy + 5, cx + i * 5, cy - 5);
                    gc.strokeLine(cx + i * 5, cy - 5, cx + i * 5 - 3, cy - 2);
                    gc.strokeLine(cx + i * 5, cy - 5, cx + i * 5 + 3, cy - 2);
                }
                break;
            case MAGNET:
                // Aimant
                gc.strokeArc(cx - 6, cy - 8, 5, 12, 90, 180, javafx.scene.shape.ArcType.OPEN);
                gc.strokeArc(cx + 1, cy - 8, 5, 12, 270, 180, javafx.scene.shape.ArcType.OPEN);
                gc.strokeLine(cx - 6, cy - 2, cx - 2, cy - 2);
                gc.strokeLine(cx + 6, cy - 2, cx + 2, cy - 2);
                break;
        }
    }
    
    public AdvancedType getAdvancedType() {
        return advancedType;
    }
}