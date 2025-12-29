// PlayerDecorator.java (Abstract)
package com.spaceinvaders.decorators;

import com.spaceinvaders.entities.Player;

/**
 * Pattern Decorator - Classe abstraite de base
 * Les décorateurs sont appliqués via les power-ups dans Player.java
 * Cette implémentation montre le concept mais utilise une approche simplifiée
 */
public abstract class PlayerDecorator {
    protected Player decoratedPlayer;
    
    public PlayerDecorator(Player player) {
        this.decoratedPlayer = player;
    }
    
    public abstract void applyEffect();
    public abstract void removeEffect();
}