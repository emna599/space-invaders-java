// SpeedBoostDecorator.java
package com.spaceinvaders.decorators;

import com.spaceinvaders.entities.Player;
import com.spaceinvaders.utils.Logger;

/**
 * Decorator Pattern - Speed Boost
 * Appliqué via PowerUp.PowerUpType.SPEED_BOOST dans Player.applyPowerUp()
 */
public class SpeedBoostDecorator extends PlayerDecorator {
    
    public SpeedBoostDecorator(Player player) {
        super(player);
        Logger.log("DECORATOR", "SpeedBoostDecorator applied to Player");
    }
    
    @Override
    public void applyEffect() {
        // Effet: Vitesse multipliée par 1.5
        // Implémenté dans Player.update() avec hasSpeedBoost()
    }
    
    @Override
    public void removeEffect() {
        Logger.log("DECORATOR", "SpeedBoostDecorator removed from Player");
    }
}