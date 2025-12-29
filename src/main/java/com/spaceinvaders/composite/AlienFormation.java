// AlienFormation.java (Composite)
package com.spaceinvaders.composite;

import javafx.scene.canvas.GraphicsContext;
import com.spaceinvaders.entities.Alien;
import com.spaceinvaders.entities.GameObject;
import com.spaceinvaders.core.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AlienFormation implements GameComponent {
    private List<Alien> aliens;
    private double moveSpeed;
    private int direction; // 1 = droite, -1 = gauche
    private double moveTimer;
    private final double MOVE_INTERVAL = 0.5;
    private Random random;
    
    public AlienFormation() {
        this.aliens = new ArrayList<>();
        this.moveSpeed = Constants.ALIEN_SPEED;
        this.direction = 1;
        this.moveTimer = 0;
        this.random = new Random();
    }
    
    @Override
    public void add(GameComponent component) {
        if (component instanceof Alien) {
            aliens.add((Alien) component);
        }
    }
    
    @Override
    public void remove(GameComponent component) {
        if (component instanceof Alien) {
            aliens.remove((Alien) component);
        }
    }
    
    public void remove(Alien alien) {
        aliens.remove(alien);
    }
    
    @Override
    public void update(double deltaTime) {
        moveTimer += deltaTime;
        
        if (moveTimer >= MOVE_INTERVAL) {
            // Déplacer tous les aliens
            for (Alien alien : aliens) {
                alien.setX(alien.getX() + moveSpeed * direction);

            }
            
            // Vérifier si changement de direction nécessaire
            if (shouldChangeDirection()) {
                direction *= -1;
                moveDown();
            }
            
            moveTimer = 0;
        }
        
        // Update individuel de chaque alien
        for (Alien alien : aliens) {
            alien.update(deltaTime);
        }
    }
    
    private boolean shouldChangeDirection() {
        for (Alien alien : aliens) {
            if (direction == 1 && alien.getX() + alien.getWidth() >= Constants.WINDOW_WIDTH - 20) {
                return true;
            }
            if (direction == -1 && alien.getX() <= 20) {
                return true;
            }
        }
        return false;
    }
    
    private void moveDown() {
        for (Alien alien : aliens) {
            alien.moveDown(20);
        }
    }
    
    @Override
    public void render(GraphicsContext gc) {
        for (Alien alien : aliens) {
            alien.render(gc);
        }
    }
    
    @Override
    public boolean isAlive() {
        return !aliens.isEmpty();
    }
    
    public Alien checkCollision(GameObject projectile) {
        for (Alien alien : aliens) {
            if (alien.checkCollision(projectile)) {
                return alien;
            }
        }
        return null;
    }
    
    public Alien getRandomAliveAlien() {
        if (aliens.isEmpty()) {
            return null;
        }
        return aliens.get(random.nextInt(aliens.size()));
    }
    
    public boolean hasReachedBottom() {
        for (Alien alien : aliens) {
            if (alien.getY() + alien.getHeight() >= Constants.WINDOW_HEIGHT - 100) {
                return true;
            }
        }
        return false;
    }
    
    public List<Alien> getAllAliens() {
        return new ArrayList<>(aliens);
    }



public void setSpeed(double speed) {
    this.moveSpeed = speed;
}

public double getSpeed() {
    return this.moveSpeed;
}

public void clear() {
    aliens.clear();
}

/**
 * Obtenir le nombre d'aliens restants
 * @return Nombre d'aliens
 */
public int getAlienCount() {
    return aliens.size();
}


}