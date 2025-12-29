package com.spaceinvaders.effects;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class ParticleEmitter {
    private List<Particle> particles;
    private double x;
    private double y;
    private ParticleSystem.ExplosionType type;
    private boolean dead;
    private Random random;
    
    public ParticleEmitter(double x, double y, ParticleSystem.ExplosionType type) {
        this.x = x;
        this.y = y;
        this.type = type;
        this.particles = new ArrayList<>();
        this.dead = false;
        this.random = new Random();
        
        createParticles();
    }
    
    private void createParticles() {
        int count = getParticleCount();
        
        for (int i = 0; i < count; i++) {
            double angle = random.nextDouble() * Math.PI * 2;
            double speed = getParticleSpeed();
            Color color = getParticleColor();
            double size = getParticleSize();
            
            particles.add(new Particle(x, y, angle, speed, color, size));
        }
    }
    
    private int getParticleCount() {
        return switch (type) {
            case SMALL -> 10;
            case MEDIUM -> 20;
            case LARGE -> 30;
            case POWER_UP -> 15;
        };
    }
    
    private double getParticleSpeed() {
        double baseSpeed = switch (type) {
            case SMALL -> 80;
            case MEDIUM -> 100;
            case LARGE -> 120;
            case POWER_UP -> 60;
        };
        return baseSpeed + random.nextDouble() * 40;
    }
    
    private Color getParticleColor() {
        return switch (type) {
            case SMALL -> Color.rgb(255, 150 + random.nextInt(50), 0);
            case MEDIUM -> Color.rgb(255, 100 + random.nextInt(100), 0);
            case LARGE -> Color.rgb(255, 50 + random.nextInt(100), 0);
            case POWER_UP -> Color.rgb(100 + random.nextInt(155), 200 + random.nextInt(55), 255);
        };
    }
    
    private double getParticleSize() {
        return switch (type) {
            case SMALL -> 2 + random.nextDouble() * 2;
            case MEDIUM -> 3 + random.nextDouble() * 3;
            case LARGE -> 4 + random.nextDouble() * 4;
            case POWER_UP -> 2 + random.nextDouble() * 3;
        };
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
        
        if (particles.isEmpty()) {
            dead = true;
        }
    }
    
    public void render(GraphicsContext gc) {
        for (Particle p : particles) {
            p.render(gc);
        }
    }
    
    public boolean isDead() {
        return dead;
    }
    
    // ============================================
    // Classe interne Particle
    // ============================================
    
    private static class Particle {
        private double x;
        private double y;
        private double vx;
        private double vy;
        private double life;
        private double maxLife;
        private Color color;
        private double size;
        
        public Particle(double x, double y, double angle, double speed, Color color, double size) {
            this.x = x;
            this.y = y;
            this.vx = Math.cos(angle) * speed;
            this.vy = Math.sin(angle) * speed;
            this.maxLife = 0.8 + Math.random() * 0.4; // 0.8 à 1.2 secondes
            this.life = maxLife;
            this.color = color;
            this.size = size;
        }
        
        public void update(double deltaTime) {
            x += vx * deltaTime;
            y += vy * deltaTime;
            
            // Gravité
            vy += 100 * deltaTime;
            
            // Friction
            vx *= 0.98;
            vy *= 0.98;
            
            life -= deltaTime;
        }
        
        public void render(GraphicsContext gc) {
            double alpha = Math.max(0, life / maxLife);
            Color fadeColor = new Color(
                color.getRed(),
                color.getGreen(),
                color.getBlue(),
                alpha
            );
            
            gc.setFill(fadeColor);
            double currentSize = size * alpha;
            gc.fillOval(x - currentSize/2, y - currentSize/2, currentSize, currentSize);
        }
        
        public boolean isDead() {
            return life <= 0;
        }
    }
}