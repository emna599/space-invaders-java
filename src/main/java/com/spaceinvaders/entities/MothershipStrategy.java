// MothershipStrategy.java
package com.spaceinvaders.entities;

import com.spaceinvaders.utils.Logger;

public class MothershipStrategy implements BossStrategy {
    
    @Override
    public void update(Boss boss, double deltaTime) {
        // Comportement: Tir en rafale
        if (boss.canShoot()) {
            // 3 projectiles en éventail
            Logger.log("BOSS", "Mothership fires burst");
        }
        
        if (boss.canSpecialAttack()) {
            executeSpecialAttack(boss);
        }
    }
    
    @Override
    public void executeSpecialAttack(Boss boss) {
        // Attaque spéciale: Spawn de mini-aliens
        Logger.log("BOSS", "Mothership spawns minions!");
    }
}