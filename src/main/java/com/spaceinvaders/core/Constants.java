package com.spaceinvaders.core;

public class Constants {
    // Dimensions de la fenêtre
    public static final int WINDOW_WIDTH = 800;
    public static final int WINDOW_HEIGHT = 600;
    
    // Dimensions du joueur
    public static final int PLAYER_WIDTH = 40;
    public static final int PLAYER_HEIGHT = 30;
    public static final double PLAYER_SPEED = 250;
    
    // Dimensions des aliens
    public static final int ALIEN_WIDTH = 35;
    public static final int ALIEN_HEIGHT = 30;
    public static final double ALIEN_SPEED = 30;
    public static final int ALIEN_ROWS = 5;
    public static final int ALIEN_COLS = 11;
    public static final int ALIEN_SPACING_X = 50;
    public static final int ALIEN_SPACING_Y = 40;
    public static final int ALIEN_START_X = 100;
    public static final int ALIEN_START_Y = 80;
    
    // Projectiles
    public static final int BULLET_WIDTH = 4;
    public static final int BULLET_HEIGHT = 15;
    public static final double BULLET_SPEED = 400;
    public static final double SHOOT_COOLDOWN = 0.5;
    
    // Power-ups
    public static final int POWERUP_WIDTH = 30;
    public static final int POWERUP_HEIGHT = 30;
    public static final double POWERUP_SPEED = 100;
    public static final double POWERUP_SPAWN_CHANCE = 0.2;
    
    // Scores
    public static final int SCORE_ALIEN_TOP = 30;
    public static final int SCORE_ALIEN_MIDDLE = 20;
    public static final int SCORE_ALIEN_BOTTOM = 10;
    public static final int SCORE_POWERUP = 50;
    
    // Gameplay
    public static final int INITIAL_LIVES = 3;
    public static final double SHIELD_DURATION = 5.0;
    public static final double SPEED_BOOST_DURATION = 5.0;


    // Boss
public static final int BOSS_WIDTH = 120;
public static final int BOSS_HEIGHT = 80;
public static final double BOSS_SPEED = 50;

// Combos
public static final double COMBO_TIMEOUT = 2.0;
public static final double COMBO_MULTIPLIER_INCREASE = 0.1;

// Niveaux
public static final int MAX_ALIEN_ROWS = 7;
public static final int MAX_ALIEN_COLS = 15;
}