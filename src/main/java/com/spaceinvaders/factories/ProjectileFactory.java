// ProjectileFactory.java
package com.spaceinvaders.factories;

import com.spaceinvaders.entities.Projectile;
import com.spaceinvaders.core.Constants;
import javafx.scene.paint.Color;

public class ProjectileFactory {
    
    public static Projectile createPlayerBullet(double x, double y) {
        return new Projectile(
            x - Constants.BULLET_WIDTH / 2,
            y,
            -Constants.BULLET_SPEED,
            Color.YELLOW,
            true
        );
    }
    
    public static Projectile createAlienBullet(double x, double y) {
        return new Projectile(
            x - Constants.BULLET_WIDTH / 2,
            y,
            Constants.BULLET_SPEED * 0.6,
            Color.RED,
            false
        );
    }
}
