// DestroyerStrategy.java
package com.spaceinvaders.entities;

import com.spaceinvaders.utils.Logger;

public class DestroyerStrategy implements BossStrategy {
    
    @Override
    public void update(Boss boss, double deltaTime) {
        // Comportement: Tir laser continu
        if (boss.canShoot()) {
            Logger.log("BOSS", "Destroyer fires laser");
        }
        
        if (boss.canSpecialAttack()) {
            executeSpecialAttack(boss);
        }
    }
    
    @Override
    public void executeSpecialAttack(Boss boss) {
        // Attaque spéciale: Barrage de missiles
        Logger.log("BOSS", "Destroyer launches missile barrage!");
    }
}