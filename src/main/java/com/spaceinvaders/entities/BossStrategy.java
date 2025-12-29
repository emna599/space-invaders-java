// BossStrategy.java (Interface)
package com.spaceinvaders.entities;

public interface BossStrategy {
    void update(Boss boss, double deltaTime);
    void executeSpecialAttack(Boss boss);
}