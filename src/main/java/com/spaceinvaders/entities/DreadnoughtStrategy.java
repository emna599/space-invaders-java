// DreadnoughtStrategy.java
package com.spaceinvaders.entities;

import com.spaceinvaders.utils.Logger;

public class DreadnoughtStrategy implements BossStrategy {
    
    @Override
    public void update(Boss boss, double deltaTime) {
        // Comportement: Tir rotatif
        if (boss.canShoot()) {
            Logger.log("BOSS", "Dreadnought fires rotating pattern");
        }
        
        if (boss.canSpecialAttack()) {
            executeSpecialAttack(boss);
        }
    }
    
    @Override
    public void executeSpecialAttack(Boss boss) {
        // Attaque spéciale: Onde de choc
        Logger.log("BOSS", "Dreadnought releases shockwave!");
    }
}