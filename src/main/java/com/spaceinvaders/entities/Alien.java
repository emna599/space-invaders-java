package com.spaceinvaders.entities;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import com.spaceinvaders.core.Constants;
import com.spaceinvaders.composite.GameComponent; // ⚠️ importer GameComponent

public class Alien extends GameObject implements GameComponent {
    private AlienType type;
    private int points;
    private Color color;
    private boolean animationFrame;
    private double animationTimer;

    public enum AlienType {
        SQUID,   // Top row - 30 points
        CRAB,    // Middle rows - 20 points
        OCTOPUS  // Bottom rows - 10 points
    }

    public Alien(double x, double y, AlienType type, int points, Color color) {
        super(x, y, Constants.ALIEN_WIDTH, Constants.ALIEN_HEIGHT);
        this.type = type;
        this.points = points;
        this.color = color;
        this.animationFrame = false;
        this.animationTimer = 0;
    }

    // --- GameComponent methods ---
    @Override
    public void add(GameComponent component) {
        // Vide : un Alien est une feuille
    }

    @Override
    public void remove(GameComponent component) {
        // Vide : un Alien est une feuille
    }

    @Override
    public boolean isAlive() {
        return super.isAlive();
    }

    // --- Update et Render ---
    @Override
    public void update(double deltaTime) {
        animationTimer += deltaTime;
        if (animationTimer >= 0.5) {
            animationFrame = !animationFrame;
            animationTimer = 0;
        }
    }

    @Override
    public void render(GraphicsContext gc) {
        gc.setFill(color);

        switch (type) {
            case SQUID:
                renderSquid(gc);
                break;
            case CRAB:
                renderCrab(gc);
                break;
            case OCTOPUS:
                renderOctopus(gc);
                break;
        }
    }

    // --- Méthodes privées de rendu ---
    private void renderSquid(GraphicsContext gc) { /* ... ton code existant ... */ }
    private void renderCrab(GraphicsContext gc) { /* ... ton code existant ... */ }
    private void renderOctopus(GraphicsContext gc) { /* ... ton code existant ... */ }

    public void moveDown(double amount) { y += amount; }

    // --- Getters ---
    public int getPoints() { return points; }
    public AlienType getType() { return type; }
}
