// PowerUpFactory.java
package com.spaceinvaders.factories;

import com.spaceinvaders.entities.PowerUp;
import com.spaceinvaders.entities.PowerUp.PowerUpType;
import com.spaceinvaders.utils.Logger;
import java.util.Random;

public class PowerUpFactory {
    private static Random random = new Random();
    
    public static PowerUp createRandomPowerUp(double x, double y) {
        PowerUpType[] types = PowerUpType.values();
        PowerUpType randomType = types[random.nextInt(types.length)];
        
        Logger.log("FACTORY", "Created " + randomType + " power-up at (" + x + "," + y + ")");
        
        return new PowerUp(x, y, randomType);
    }
    
    public static PowerUp createSpecificPowerUp(double x, double y, PowerUpType type) {
        Logger.log("FACTORY", "Created " + type + " power-up at (" + x + "," + y + ")");
        return new PowerUp(x, y, type);
    }
}