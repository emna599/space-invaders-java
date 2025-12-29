// GameManager.java - SINGLETON PATTERN
package com.spaceinvaders.core;

import javafx.stage.Stage;
import javafx.scene.input.KeyCode;
import javafx.scene.canvas.GraphicsContext;
import com.spaceinvaders.states.*;
import com.spaceinvaders.ui.GameScene;
import com.spaceinvaders.utils.Logger;
import java.util.HashSet;
import java.util.Set;

public class GameManager {
    private static GameManager instance;
    private GameState currentState;
    private GameScene gameScene;
    private Stage stage;
    private int score;
    private int lives;
    private int level;
    private Set<KeyCode> pressedKeys;
    
    private GameManager() {
        this.score = 0;
        this.lives = Constants.INITIAL_LIVES;
        this.level = 1;
        this.pressedKeys = new HashSet<>();
        Logger.log("INFO", "GameManager initialized");
    }
    
    public static GameManager getInstance() {
        if (instance == null) {
            instance = new GameManager();
        }
        return instance;
    }
    
    public void initGame(Stage stage) {
        this.stage = stage;
        this.gameScene = new GameScene(Constants.WINDOW_WIDTH, Constants.WINDOW_HEIGHT);
        stage.setScene(gameScene.getScene());
        setState(new MenuState());
    }
    
    public void setState(GameState newState) {
        if (currentState != null) {
            currentState.exit(this);
        }
        currentState = newState;
        currentState.enter(this);
    }
    
    public void update(double deltaTime) {
        if (currentState != null) {
            currentState.update(deltaTime);
        }
    }
    
    public void render(GraphicsContext gc) {
        if (currentState != null) {
            currentState.render(gc);
        }
    }
    
    public void handleKeyPressed(KeyCode key) {
        pressedKeys.add(key);
        if (currentState != null) {
            currentState.handleInput(key);
        }
    }
    
    public void handleKeyReleased(KeyCode key) {
        pressedKeys.remove(key);
    }
    
    public boolean isKeyPressed(KeyCode key) {
        return pressedKeys.contains(key);
    }
    
    public void addScore(int points) {
        this.score += points;
        Logger.log("SCORE", "Score: " + score + " (+" + points + ")");
    }
    
    public void loseLife() {
        lives--;
        Logger.log("GAME", "Life lost. Lives remaining: " + lives);
        if (lives <= 0) {
            setState(new GameOverState());
        }
    }
    
    public void resetGame() {
        score = 0;
        lives = Constants.INITIAL_LIVES;
        level = 1;
        Logger.log("INFO", "Game reset");
    }
    
    // Getters
    public int getScore() { return score; }
    public int getLives() { return lives; }
    public int getLevel() { return level; }
    public void incrementLevel() { level++; }
    public GameScene getGameScene() { return gameScene; }
    
    // Getter pour l'état courant
public GameState getState() {
    return currentState;
}

}
