// ScoreObserver.java
package com.spaceinvaders.core;

public interface ScoreObserver {
    void onScoreChanged(int newScore, int combo, double multiplier);
}