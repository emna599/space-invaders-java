// MenuState.java - VERSION CORRIGÉE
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

public class MenuState implements GameState {
    
    @Override
    public void enter(GameManager context) {
        Logger.log("STATE", "Game: -> MENU");
        
        // Démarrer la musique du menu
        SoundManager.getInstance().playMusic("menu");
    }
    
    @Override
    public void update(double deltaTime) {
        // Menu n'a pas besoin d'update
    }
    
    @Override
    public void render(GraphicsContext gc) {
        // Fond noir
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, Constants.WINDOW_WIDTH, Constants.WINDOW_HEIGHT);
        
        // Titre
        gc.setFill(Color.LIME);
        gc.setFont(Font.font("Monospace", 50));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("SPACE INVADERS", Constants.WINDOW_WIDTH / 2, 150);
        
        // Sous-titre
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font("Monospace", 20));
        gc.fillText("Design Patterns Project", Constants.WINDOW_WIDTH / 2, 190);
        
        // Instructions
        gc.setFont(Font.font("Monospace", 18));
        gc.fillText("Press SPACE to Start", Constants.WINDOW_WIDTH / 2, 300);
        gc.fillText("Press ESC to Quit", Constants.WINDOW_WIDTH / 2, 330);
        
        // Contrôles
        gc.setFont(Font.font("Monospace", 14));
        gc.setFill(Color.CYAN);
        gc.fillText("Controls:", Constants.WINDOW_WIDTH / 2, 400);
        gc.setFill(Color.WHITE);
        gc.fillText("← → : Move", Constants.WINDOW_WIDTH / 2, 425);
        gc.fillText("SPACE : Shoot", Constants.WINDOW_WIDTH / 2, 445);
        gc.fillText("P : Pause", Constants.WINDOW_WIDTH / 2, 465);
        
        // Options son/musique
        gc.setFont(Font.font("Monospace", 12));
        gc.setFill(Color.YELLOW);
        gc.fillText("S : Sound Effects (" + 
            (SoundManager.getInstance().isSoundEnabled() ? "ON" : "OFF") + ")", 
            Constants.WINDOW_WIDTH / 2, 510);
        gc.fillText("M : Music (" + 
            (SoundManager.getInstance().isMusicEnabled() ? "ON" : "OFF") + ")", 
            Constants.WINDOW_WIDTH / 2, 530);
        
        // ✅ CORRECTION : 7 patterns au lieu de 6
        // Crédits
        gc.setFont(Font.font("Monospace", 10));
        gc.setFill(Color.GRAY);
        gc.fillText("Patterns: Singleton, State, Composite, Factory, Strategy, Observer, Decorator", 
                   Constants.WINDOW_WIDTH / 2, 570);
    }
    
    @Override
    public void handleInput(KeyCode key) {
        if (key == KeyCode.SPACE) {
            SoundManager.getInstance().playSound(SoundManager.Sound.MENU_SELECT);
            SoundManager.getInstance().stopMusic();
            GameManager.getInstance().setState(new PlayingState());
        } else if (key == KeyCode.ESCAPE) {
            System.exit(0);
        } else if (key == KeyCode.S) {
            SoundManager.getInstance().toggleSound();
        } else if (key == KeyCode.M) {
            SoundManager.getInstance().toggleMusic();
        }
    }
    
    @Override
    public void exit(GameManager context) {
        Logger.log("STATE", "Game: MENU -> PLAYING");
    }
}