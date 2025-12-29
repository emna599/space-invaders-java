// VictoryState.java - AVEC SONS INTÉGRÉS
package com.spaceinvaders.states;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import com.spaceinvaders.core.GameManager;
import com.spaceinvaders.core.ScoreManager;
import com.spaceinvaders.core.Constants;
import com.spaceinvaders.ui.SoundManager;
import com.spaceinvaders.utils.Logger;

public class VictoryState implements GameState {
    private int finalScore;
    
    @Override
    public void enter(GameManager context) {
        Logger.log("STATE", "Game: PLAYING -> VICTORY");
        
        finalScore = ScoreManager.getInstance().getScore();
        
        // Son de victoire
        SoundManager.getInstance().playSound(SoundManager.Sound.LEVEL_COMPLETE);
        
        Logger.log("INFO", "Victory! Final score: " + finalScore);
    }
    
    @Override
    public void update(double deltaTime) {
        // Rien
    }
    
    @Override
    public void render(GraphicsContext gc) {
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, Constants.WINDOW_WIDTH, Constants.WINDOW_HEIGHT);
        
        gc.setFill(Color.LIME);
        gc.setFont(Font.font("Monospace", 50));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("VICTORY!", Constants.WINDOW_WIDTH / 2, 200);
        
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font("Monospace", 24));
        gc.fillText("Score: " + finalScore, Constants.WINDOW_WIDTH / 2, 280);
        
        gc.setFont(Font.font("Monospace", 18));
        gc.fillText("Press SPACE to Continue", Constants.WINDOW_WIDTH / 2, 350);
        gc.fillText("Press ESC for Main Menu", Constants.WINDOW_WIDTH / 2, 380);
    }
    
    @Override
    public void handleInput(KeyCode key) {
        if (key == KeyCode.SPACE) {
            SoundManager.getInstance().playSound(SoundManager.Sound.MENU_SELECT);
            GameManager gm = GameManager.getInstance();
            gm.incrementLevel();
            gm.setState(new PlayingState());
        } else if (key == KeyCode.ESCAPE) {
            SoundManager.getInstance().playSound(SoundManager.Sound.MENU_SELECT);
            GameManager.getInstance().resetGame();
            GameManager.getInstance().setState(new MenuState());
        }
    }
    
    @Override
    public void exit(GameManager context) {
        Logger.log("STATE", "Game: VICTORY -> PLAYING (Level " + 
                  context.getLevel() + ")");
    }
}