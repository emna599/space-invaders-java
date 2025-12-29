// GameScene.java
package com.spaceinvaders.ui;

import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.scene.input.KeyCode;
import com.spaceinvaders.core.GameLoop;
import com.spaceinvaders.core.GameManager;

public class GameScene {
    private Scene scene;
    private Canvas canvas;
    private GameLoop gameLoop;
    
    public GameScene(double width, double height) {
        // Créer le canvas
        canvas = new Canvas(width, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        
        // Layout
        StackPane root = new StackPane(canvas);
        root.setStyle("-fx-background-color: black;");
        
        // Créer la scène
        scene = new Scene(root, width, height);
        
        // Configuration des inputs
        setupInput();
        
        // Démarrer la boucle de jeu
        gameLoop = new GameLoop(gc);
        gameLoop.start();
    }
    
    private void setupInput() {
        // Key Pressed
        scene.setOnKeyPressed(event -> {
            KeyCode key = event.getCode();
            GameManager.getInstance().handleKeyPressed(key);
        });
        
        // Key Released
        scene.setOnKeyReleased(event -> {
            KeyCode key = event.getCode();
            GameManager.getInstance().handleKeyReleased(key);
        });
        
        // Focus du canvas
        canvas.setFocusTraversable(true);
        canvas.requestFocus();
    }
    
    public Scene getScene() {
        return scene;
    }
    
    public void stop() {
        gameLoop.stop();
    }
}