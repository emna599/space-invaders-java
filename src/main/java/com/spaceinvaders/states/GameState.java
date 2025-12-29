package com.spaceinvaders.states;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import com.spaceinvaders.core.GameManager;

public interface GameState {
    void enter(GameManager context);
    void update(double deltaTime);
    void render(GraphicsContext gc);
    void handleInput(KeyCode key);
    void exit(GameManager context);
}