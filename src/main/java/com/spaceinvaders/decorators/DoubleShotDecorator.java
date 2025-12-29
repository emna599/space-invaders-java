// DoubleShotDecorator.java
package com.spaceinvaders.decorators;

import com.spaceinvaders.entities.Player;
import com.spaceinvaders.utils.Logger;

/**
 * Decorator Pattern - Double Shot
 * Appliqué via PowerUp.PowerUpType.DOUBLE_SHOT dans Player.applyPowerUp()
 */
public class DoubleShotDecorator extends PlayerDecorator {
    
    public DoubleShotDecorator(Player player) {
        super(player);
        Logger.log("DECORATOR", "DoubleShotDecorator applied to Player");
    }
    
    @Override
    public void applyEffect() {
        // Effet: Tire 2 projectiles au lieu de 1
        // Implémenté dans Player.shoot() avec hasDoubleShot()
    }
    
    @Override
    public void removeEffect() {
        Logger.log("DECORATOR", "DoubleShotDecorator removed from Player");
    }
}