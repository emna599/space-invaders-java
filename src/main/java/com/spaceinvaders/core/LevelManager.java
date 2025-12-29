// LevelManager.java - VERSION CORRIGÉE
package com.spaceinvaders.core;

import com.spaceinvaders.utils.Logger;

public class LevelManager {
    private static LevelManager instance;
    private int currentLevel;
    private LevelConfig currentConfig;
    
    private LevelManager() {
        this.currentLevel = 1;
        loadLevel(1);
    }
    
    public static LevelManager getInstance() {
        if (instance == null) {
            instance = new LevelManager();
        }
        return instance;
    }
    
    public void loadLevel(int level) {
        this.currentLevel = level;
        this.currentConfig = createLevelConfig(level);
        Logger.log("LEVEL", "Loading level " + level);
    }
    
    private LevelConfig createLevelConfig(int level) {
        LevelConfig config = new LevelConfig();
        
        // ✅ CORRECTION : Configuration progressive des niveaux
        
        // Boss tous les 5 niveaux (5, 10, 15, ...)
        config.hasBoss = (level % 5 == 0);
        
        if (config.hasBoss) {
            // ✅ Niveau BOSS : Pas d'aliens normaux, juste le boss
            config.alienSpeed = 0;
            config.alienRows = 0;
            config.alienCols = 0;
            config.alienShootFrequency = 0;
            config.powerUpChance = 0;
            config.alienPattern = AlienPattern.BOSS;
        } else {
            // ✅ Niveau NORMAL : Configuration progressive
            config.alienSpeed = 30 + (level * 5);
            
            // Augmentation progressive de la difficulté
            if (level <= 2) {
                config.alienRows = 2;
                config.alienCols = 5;
            } else if (level <= 4) {
                config.alienRows = 3;
                config.alienCols = 6;
            } else if (level <= 7) {
                config.alienRows = 3;
                config.alienCols = 7;
            } else {
                config.alienRows = 4;
                config.alienCols = 8;
            }
            
            config.alienShootFrequency = Math.max(1.0, 2.5 - (level * 0.2));
            config.powerUpChance = 0.3;
            
            // Patterns variés
            config.alienPattern = getAlienPattern(level);
        }
        
        config.backgroundColor = getLevelColor(level);
        
        Logger.log("LEVEL", String.format("Level %d: Speed=%.1f, Rows=%d, Cols=%d, Boss=%b, Pattern=%s",
            level, config.alienSpeed, config.alienRows, config.alienCols, config.hasBoss, config.alienPattern));
        
        return config;
    }
    
    private String getLevelColor(int level) {
        String[] colors = {
            "#000000", // Noir - Niveau 1
            "#001a33", // Bleu foncé - Niveau 2-3
            "#1a0033", // Violet foncé - Niveau 4-5
            "#330000", // Rouge foncé - Niveau 6-7
            "#003300"  // Vert foncé - Niveau 8+
        };
        int index = Math.min((level - 1) / 2, colors.length - 1);
        return colors[index];
    }
    
    private AlienPattern getAlienPattern(int level) {
        // ✅ CORRECTION : Ne retourner BOSS que pour les niveaux boss
        if (level % 5 == 0) {
            return AlienPattern.BOSS;
        }
        
        // Rotation des patterns pour les niveaux normaux
        int patternIndex = (level - 1) % 4;
        return switch (patternIndex) {
            case 0 -> AlienPattern.STANDARD;
            case 1 -> AlienPattern.V_SHAPE;
            case 2 -> AlienPattern.DIAMOND;
            case 3 -> AlienPattern.WAVE;
            default -> AlienPattern.STANDARD;
        };
    }
    
    public void nextLevel() {
        currentLevel++;
        loadLevel(currentLevel);
    }
    
    public LevelConfig getCurrentConfig() {
        return currentConfig;
    }
    
    public int getCurrentLevel() {
        return currentLevel;
    }
    
    public void reset() {
        currentLevel = 1;
        loadLevel(1);
    }
}