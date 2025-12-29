// AlienFactory.java
package com.spaceinvaders.factories;

import com.spaceinvaders.entities.Alien;
import com.spaceinvaders.entities.Alien.AlienType;
import com.spaceinvaders.core.Constants;
import com.spaceinvaders.utils.Logger;
import javafx.scene.paint.Color;

public class AlienFactory {
    
    public static Alien createAlien(int row, double x, double y) {
        AlienType type;
        int points;
        Color color;
        
        // Déterminer le type selon la rangée
        if (row == 0) {
            // Rangée du haut - Squid
            type = AlienType.SQUID;
            points = Constants.SCORE_ALIEN_TOP;
            color = Color.PURPLE;
        } else if (row <= 2) {
            // Rangées du milieu - Crab
            type = AlienType.CRAB;
            points = Constants.SCORE_ALIEN_MIDDLE;
            color = Color.CYAN;
        } else {
            // Rangées du bas - Octopus
            type = AlienType.OCTOPUS;
            points = Constants.SCORE_ALIEN_BOTTOM;
            color = Color.LIME;
        }
        
        Alien alien = new Alien(x, y, type, points, color);
        Logger.log("FACTORY", "Created " + type + " alien at (" + x + "," + y + ")");
        
        return alien;
    }
    
    // Overload pour compatibilité
    public static Alien createAlien(int row) {
        return createAlien(row, 0, 0);
    }
}