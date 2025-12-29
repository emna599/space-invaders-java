// GameOverState.java - AVEC SONS INTÉGRÉS
package com.spaceinvaders.states;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import com.spaceinvaders.core.GameManager;
import com.spaceinvaders.core.Constants;
import com.spaceinvaders.core.ScoreManager;
import com.spaceinvaders.ui.SoundManager;
import com.spaceinvaders.utils.Logger;

public class GameOverState implements GameState {
    private int finalScore;
    private int maxCombo;
    
    @Override
    public void enter(GameManager context) {
        Logger.log("STATE", "Game: PLAYING -> GAME_OVER");
        
        ScoreManager sm = ScoreManager.getInstance();
        finalScore = sm.getScore();
        maxCombo = sm.getMaxCombo();
        
        // Stopper la musique et jouer le son game over
        SoundManager.getInstance().stopMusic();
        SoundManager.getInstance().playSound(SoundManager.Sound.GAME_OVER);
        
        Logger.log("INFO", "Final score: " + finalScore + " - Max Combo: " + maxCombo);
    }
    
    @Override
    public void update(double deltaTime) {
        // Rien à update
    }
    
    @Override
    public void render(GraphicsContext gc) {
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, Constants.WINDOW_WIDTH, Constants.WINDOW_HEIGHT);
        
        gc.setFill(Color.RED);
        gc.setFont(Font.font("Monospace", 50));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("GAME OVER", Constants.WINDOW_WIDTH / 2, 200);
        
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font("Monospace", 24));
        gc.fillText("Final Score: " + finalScore, Constants.WINDOW_WIDTH / 2, 280);
        
        if (maxCombo > 1) {
            gc.setFill(Color.YELLOW);
            gc.setFont(Font.font("Monospace", 20));
            gc.fillText("Best Combo: x" + maxCombo, Constants.WINDOW_WIDTH / 2, 310);
        }
        
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font("Monospace", 18));
        gc.fillText("Press SPACE to Restart", Constants.WINDOW_WIDTH / 2, 350);
        gc.fillText("Press ESC for Main Menu", Constants.WINDOW_WIDTH / 2, 380);
    }
    
    @Override
    public void handleInput(KeyCode key) {
        if (key == KeyCode.SPACE) {
            SoundManager.getInstance().playSound(SoundManager.Sound.MENU_SELECT);
            ScoreManager.getInstance().reset();
            GameManager.getInstance().resetGame();
            GameManager.getInstance().setState(new PlayingState());
        } else if (key == KeyCode.ESCAPE) {
            SoundManager.getInstance().playSound(SoundManager.Sound.MENU_SELECT);
            ScoreManager.getInstance().reset();
            GameManager.getInstance().resetGame();
            GameManager.getInstance().setState(new MenuState());
        }
    }
    
    @Override
    public void exit(GameManager context) {
        // Cleanup
    }
}