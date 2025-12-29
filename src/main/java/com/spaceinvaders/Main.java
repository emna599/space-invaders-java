// Main.java
package com.spaceinvaders;

import javafx.application.Application;
import javafx.stage.Stage;
import com.spaceinvaders.core.GameManager;
import com.spaceinvaders.utils.Logger;

public class Main extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        Logger.log("INFO", "Application started");
        
        primaryStage.setTitle("Space Invaders - Design Patterns Project");
        primaryStage.setWidth(800);
        primaryStage.setHeight(600);
        primaryStage.setResizable(false);
        
        GameManager gameManager = GameManager.getInstance();
        gameManager.initGame(primaryStage);
        
        primaryStage.setOnCloseRequest(e -> {
            Logger.log("INFO", "Application closed");
            Logger.close();
        });
        
        primaryStage.show();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}