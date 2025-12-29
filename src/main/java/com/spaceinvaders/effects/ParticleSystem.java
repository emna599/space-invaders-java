// ParticleSystem.java - COMPOSITE PATTERN
package com.spaceinvaders.effects;

import javafx.scene.canvas.GraphicsContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ParticleSystem {
    private List<ParticleEmitter> emitters;
    
    public ParticleSystem() {
        this.emitters = new ArrayList<>();
    }
    
    public void createExplosion(double x, double y, ExplosionType type) {
        ParticleEmitter emitter = new ParticleEmitter(x, y, type);
        emitters.add(emitter);
    }
    
    public void update(double deltaTime) {
        Iterator<ParticleEmitter> it = emitters.iterator();
        while (it.hasNext()) {
            ParticleEmitter emitter = it.next();
            emitter.update(deltaTime);
            if (emitter.isDead()) {
                it.remove();
            }
        }
    }
    
    public void render(GraphicsContext gc) {
        for (ParticleEmitter emitter : emitters) {
            emitter.render(gc);
        }
    }
    
    public enum ExplosionType {
        SMALL,      // Alien normal
        MEDIUM,     // Alien spécial
        LARGE,      // Boss
        POWER_UP    // Collecte de power-up
    }
}
