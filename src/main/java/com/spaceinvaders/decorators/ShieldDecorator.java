// ShieldDecorator.java
package com.spaceinvaders.decorators;

import com.spaceinvaders.entities.Player;
import com.spaceinvaders.utils.Logger;

/**
 * Decorator Pattern - Shield
 * Appliqué via PowerUp.PowerUpType.SHIELD dans Player.applyPowerUp()
 */
public class ShieldDecorator extends PlayerDecorator {
    
    public ShieldDecorator(Player player) {
        super(player);
        Logger.log("DECORATOR", "ShieldDecorator applied to Player");
    }
    
    @Override
    public void applyEffect() {
        // Effet: Le joueur absorbe les hits sans perdre de vie
        // Implémenté dans Player.hasShield()
    }
    
    @Override
    public void removeEffect() {
        Logger.log("DECORATOR", "ShieldDecorator removed from Player");
    }
}