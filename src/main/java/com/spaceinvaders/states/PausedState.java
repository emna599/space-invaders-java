// PausedState.java - VERSION CORRIGÉE
package com.spaceinvaders.states;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import com.spaceinvaders.core.GameManager;
import com.spaceinvaders.core.Constants;
import com.spaceinvaders.ui.SoundManager;
import com.spaceinvaders.utils.Logger;

public class PausedState implements GameState {
    private PlayingState previousState;
    
    public PausedState(PlayingState previousState) {
        this.previousState = previousState;
    }
    
    @Override
    public void enter(GameManager context) {
        Logger.log("STATE", "Game: PLAYING -> PAUSED");
        
        // Mettre en pause la musique
        SoundManager.getInstance().pauseMusic();
    }
    
    @Override
    public void update(double deltaTime) {
        // Pas d'update en pause
    }
    
    @Override
    public void render(GraphicsContext gc) {
        // Render l'état précédent en arrière-plan
        previousState.render(gc);
        
        // Overlay semi-transparent
        gc.setFill(new Color(0, 0, 0, 0.7));
        gc.fillRect(0, 0, Constants.WINDOW_WIDTH, Constants.WINDOW_HEIGHT);
        
        // Texte PAUSED
        gc.setFill(Color.YELLOW);
        gc.setFont(Font.font("Monospace", 50));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("PAUSED", Constants.WINDOW_WIDTH / 2, Constants.WINDOW_HEIGHT / 2 - 20);
        
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font("Monospace", 18));
        gc.fillText("Press P to Resume", Constants.WINDOW_WIDTH / 2, Constants.WINDOW_HEIGHT / 2 + 30);
        gc.fillText("Press ESC to Main Menu", Constants.WINDOW_WIDTH / 2, Constants.WINDOW_HEIGHT / 2 + 60);
        
        // Afficher état son/musique
        gc.setFont(Font.font("Monospace", 12));
        gc.setFill(Color.GRAY);
        gc.fillText("Sound: " + (SoundManager.getInstance().isSoundEnabled() ? "ON" : "OFF") + 
                   " | Music: " + (SoundManager.getInstance().isMusicEnabled() ? "ON" : "OFF"),
                   Constants.WINDOW_WIDTH / 2, Constants.WINDOW_HEIGHT - 30);
    }
    
    @Override
    public void handleInput(KeyCode key) {
        // ✅ CORRECTION : Utiliser P pour reprendre (pas ESPACE)
        if (key == KeyCode.P) {
            // Reprendre la musique
            SoundManager.getInstance().resumeMusic();
            GameManager.getInstance().setState(previousState);
        } else if (key == KeyCode.ESCAPE) {
            // Stopper la musique
            SoundManager.getInstance().stopMusic();
            GameManager.getInstance().setState(new MenuState());
        }
    }
    
    @Override
    public void exit(GameManager context) {
        Logger.log("STATE", "Game: PAUSED -> PLAYING");
    }
}