// SoundManager.java - SINGLETON PATTERN
package com.spaceinvaders.ui;

import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import com.spaceinvaders.utils.Logger;
import java.util.HashMap;
import java.util.Map;

public class SoundManager {
    private static SoundManager instance;
    private Map<String, AudioClip> soundEffects;
    private MediaPlayer musicPlayer;
    private boolean soundEnabled;
    private boolean musicEnabled;
    private double soundVolume;
    private double musicVolume;
    
    // Enum pour les sons
    public enum Sound {
        PLAYER_SHOOT("shoot"),
        ALIEN_SHOOT("alien_shoot"),
        EXPLOSION_SMALL("explosion_small"),
        EXPLOSION_MEDIUM("explosion_medium"),
        EXPLOSION_LARGE("explosion_large"),
        POWERUP_COLLECT("powerup"),
        SHIELD_HIT("shield_hit"),
        LIFE_LOST("life_lost"),
        LEVEL_COMPLETE("level_complete"),
        GAME_OVER("game_over"),
        BOSS_APPEAR("boss_appear"),
        MENU_SELECT("menu_select");
        
        private final String filename;
        
        Sound(String filename) {
            this.filename = filename;
        }
        
        public String getFilename() {
            return filename;
        }
    }
    
    private SoundManager() {
        soundEffects = new HashMap<>();
        soundEnabled = true;
        musicEnabled = true;
        soundVolume = 0.5; // 50% par défaut
        musicVolume = 0.3; // 30% pour la musique de fond
        
        loadSounds();
        Logger.log("AUDIO", "SoundManager initialized");
    }
    
    public static SoundManager getInstance() {
        if (instance == null) {
            instance = new SoundManager();
        }
        return instance;
    }
    
    private void loadSounds() {
        for (Sound sound : Sound.values()) {
            try {
                // Essayer de charger depuis resources/sounds/
                String path = "/sounds/" + sound.getFilename() + ".wav";
                var resource = getClass().getResource(path);
                
                if (resource != null) {
                    AudioClip clip = new AudioClip(resource.toString());
                    clip.setVolume(soundVolume);
                    soundEffects.put(sound.name(), clip);
                    Logger.log("AUDIO", "Loaded sound: " + sound.name());
                } else {
                    Logger.log("AUDIO", "Sound file not found: " + path + " (will use silence)");
                }
            } catch (Exception e) {
                Logger.log("AUDIO", "Error loading sound " + sound.name() + ": " + e.getMessage());
            }
        }
    }
    
    public void playSound(Sound sound) {
        playSound(sound.name());
    }
    
    public void playSound(String soundName) {
        if (!soundEnabled) return;
        
        AudioClip clip = soundEffects.get(soundName);
        if (clip != null) {
            try {
                clip.play();
            } catch (Exception e) {
                Logger.log("AUDIO", "Error playing sound: " + soundName);
            }
        }
    }
    
    public void playMusic(String musicFile) {
        if (!musicEnabled) return;
        
        try {
            stopMusic(); // Arrêter la musique précédente
            
            String path = "/music/" + musicFile + ".mp3";
            var resource = getClass().getResource(path);
            
            if (resource != null) {
                Media media = new Media(resource.toString());
                musicPlayer = new MediaPlayer(media);
                musicPlayer.setVolume(musicVolume);
                musicPlayer.setCycleCount(MediaPlayer.INDEFINITE); // Loop
                musicPlayer.play();
                Logger.log("AUDIO", "Playing music: " + musicFile);
            }
        } catch (Exception e) {
            Logger.log("AUDIO", "Error playing music: " + e.getMessage());
        }
    }
    
    public void stopMusic() {
        if (musicPlayer != null) {
            musicPlayer.stop();
            musicPlayer = null;
        }
    }
    
    public void pauseMusic() {
        if (musicPlayer != null) {
            musicPlayer.pause();
        }
    }
    
    public void resumeMusic() {
        if (musicPlayer != null && musicEnabled) {
            musicPlayer.play();
        }
    }
    
    // Contrôles du volume
    public void setSoundVolume(double volume) {
        this.soundVolume = Math.max(0.0, Math.min(1.0, volume));
        soundEffects.values().forEach(clip -> clip.setVolume(this.soundVolume));
        Logger.log("AUDIO", "Sound volume set to: " + (int)(this.soundVolume * 100) + "%");
    }
    
    public void setMusicVolume(double volume) {
        this.musicVolume = Math.max(0.0, Math.min(1.0, volume));
        if (musicPlayer != null) {
            musicPlayer.setVolume(this.musicVolume);
        }
        Logger.log("AUDIO", "Music volume set to: " + (int)(this.musicVolume * 100) + "%");
    }
    
    // Toggle son/musique
    public void toggleSound() {
        soundEnabled = !soundEnabled;
        Logger.log("AUDIO", "Sound effects: " + (soundEnabled ? "ON" : "OFF"));
    }
    
    public void toggleMusic() {
        musicEnabled = !musicEnabled;
        if (musicEnabled) {
            resumeMusic();
        } else {
            pauseMusic();
        }
        Logger.log("AUDIO", "Music: " + (musicEnabled ? "ON" : "OFF"));
    }
    
    // Getters
    public boolean isSoundEnabled() { return soundEnabled; }
    public boolean isMusicEnabled() { return musicEnabled; }
    public double getSoundVolume() { return soundVolume; }
    public double getMusicVolume() { return musicVolume; }
    
    // Cleanup
    public void dispose() {
        stopMusic();
        soundEffects.clear();
        Logger.log("AUDIO", "SoundManager disposed");
    }
}