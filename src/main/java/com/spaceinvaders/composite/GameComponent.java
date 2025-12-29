// GameComponent.java (Interface)
package com.spaceinvaders.composite;

import javafx.scene.canvas.GraphicsContext;
import com.spaceinvaders.entities.GameObject;

public interface GameComponent {
    void update(double deltaTime);
    void render(GraphicsContext gc);
    void add(GameComponent component);
    void remove(GameComponent component);
    boolean isAlive();
}