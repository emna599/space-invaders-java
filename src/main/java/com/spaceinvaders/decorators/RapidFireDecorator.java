// RapidFireDecorator.java
package com.spaceinvaders.decorators;

import com.spaceinvaders.entities.Player;
import com.spaceinvaders.utils.Logger;

/**
 * Decorator Pattern - Rapid Fire
 * Appliqué via PowerUp.PowerUpType.RAPID_FIRE dans Player.applyPowerUp()
 */
public class RapidFireDecorator extends PlayerDecorator {
    
    public RapidFireDecorator(Player player) {
        super(player);
        Logger.log("DECORATOR", "RapidFireDecorator applied to Player");
    }
    
    @Override
    public void applyEffect() {
        // Effet: Réinitialise le cooldown de tir
        // Implémenté dans Player.applyPowerUp()
    }
    
    @Override
    public void removeEffect() {
        // Effet ponctuel, pas de retrait
    }
}