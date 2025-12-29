// ScoreManager.java - OBSERVER PATTERN
package com.spaceinvaders.core;

import com.spaceinvaders.utils.Logger;
import java.util.ArrayList;
import java.util.List;

public class ScoreManager {
    private static ScoreManager instance;
    private int score;
    private int combo;
    private double comboTimer;
    private double multiplier;
    private int maxCombo;
    private List<ScoreObserver> observers;
    
    private ScoreManager() {
        this.score = 0;
        this.combo = 0;
        this.comboTimer = 0;
        this.multiplier = 1.0;
        this.observers = new ArrayList<>();
    }
    
    public static ScoreManager getInstance() {
        if (instance == null) {
            instance = new ScoreManager();
        }
        return instance;
    }
    
    public void update(double deltaTime) {
        if (combo > 0) {
            comboTimer -= deltaTime;
            if (comboTimer <= 0) {
                resetCombo();
            }
        }
    }
    
    public void addKill(int basePoints) {
        combo++;
        comboTimer = 2.0; // 2 secondes pour maintenir le combo
        

          // ✅ Mettre à jour le max combo
    if (combo > maxCombo) {
        maxCombo = combo;
    }


        // Multiplier augmente avec le combo
        multiplier = 1.0 + (combo * 0.1); // +10% par combo
        
        int points = (int) (basePoints * multiplier);
        score += points;
        
        Logger.log("SCORE", String.format("Kill! +%d points (x%.1f) - Combo: %d", 
            points, multiplier, combo));
        
        notifyObservers();
    }
    
    private void resetCombo() {
        if (combo > 0) {
            Logger.log("SCORE", "Combo broken! Max combo: " + combo);
        }
        combo = 0;
        multiplier = 1.0;
        notifyObservers();
    }
    
    public void addObserver(ScoreObserver observer) {
        observers.add(observer);
    }
    
    private void notifyObservers() {
        for (ScoreObserver observer : observers) {
            observer.onScoreChanged(score, combo, multiplier);
        }
    }
    
    public void reset() {
        score = 0;
        resetCombo();
        maxCombo = 0;
        notifyObservers();
    }
    
    // Getters
    public int getScore() { return score; }
    public int getCombo() { return combo; }
    public double getMultiplier() { return multiplier; }
    public int getMaxCombo() { 
    return maxCombo; 
}
}