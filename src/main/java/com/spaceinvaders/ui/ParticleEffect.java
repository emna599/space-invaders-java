// ParticleEffect.java (Bonus - pour les explosions)
package com.spaceinvaders.ui;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public class ParticleEffect {
    private List<Particle> particles;
    
    public ParticleEffect() {
        particles = new ArrayList<>();
    }
    
    public void createExplosion(double x, double y) {
        for (int i = 0; i < 20; i++) {
            double angle = Math.random() * Math.PI * 2;
            double speed = 50 + Math.random() * 100;
            particles.add(new Particle(x, y, angle, speed));
        }
    }
    
    public void update(double deltaTime) {
        Iterator<Particle> it = particles.iterator();
        while (it.hasNext()) {
            Particle p = it.next();
            p.update(deltaTime);
            if (p.isDead()) {
                it.remove();
            }
        }
    }
    
    public void render(GraphicsContext gc) {
        for (Particle p : particles) {
            p.render(gc);
        }
    }
    
    private static class Particle {
        double x, y;
        double vx, vy;
        double life;
        Color color;
        
        Particle(double x, double y, double angle, double speed) {
            this.x = x;
            this.y = y;
            this.vx = Math.cos(angle) * speed;
            this.vy = Math.sin(angle) * speed;
            this.life = 1.0;
            this.color = new Color(
                0.8 + Math.random() * 0.2,
                0.3 + Math.random() * 0.3,
                0,
                1
            );
        }
        
        void update(double deltaTime) {
            x += vx * deltaTime;
            y += vy * deltaTime;
            life -= deltaTime * 2;
        }
        
        void render(GraphicsContext gc) {
            gc.setFill(new Color(color.getRed(), color.getGreen(), color.getBlue(), life));
            gc.fillOval(x, y, 3, 3);
        }
        
        boolean isDead() {
            return life <= 0;
        }
    }
}