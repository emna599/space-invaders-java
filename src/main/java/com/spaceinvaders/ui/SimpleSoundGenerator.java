// SimpleSoundGenerator.java
// Générateur de sons synthétiques simples si vous n'avez pas de fichiers .wav
package com.spaceinvaders.ui;

import javax.sound.sampled.*;
import java.io.*;
import com.spaceinvaders.utils.Logger;

public class SimpleSoundGenerator {
    
    private static final int SAMPLE_RATE = 22050;
    
    /**
     * Génère un son simple et le sauvegarde en WAV
     * @param filename Nom du fichier (sans extension)
     * @param frequency Fréquence en Hz
     * @param duration Durée en secondes
     * @param waveType Type d'onde: "sine", "square", "sawtooth"
     */
    public static void generateSound(String filename, double frequency, double duration, String waveType) {
        try {
            int numSamples = (int) (SAMPLE_RATE * duration);
            byte[] buffer = new byte[numSamples];
            
            for (int i = 0; i < numSamples; i++) {
                double angle = 2.0 * Math.PI * i / (SAMPLE_RATE / frequency);
                double sample = 0;
                
                switch (waveType.toLowerCase()) {
                    case "sine":
                        sample = Math.sin(angle);
                        break;
                    case "square":
                        sample = Math.sin(angle) > 0 ? 1.0 : -1.0;
                        break;
                    case "sawtooth":
                        sample = 2.0 * (angle / (2.0 * Math.PI) - Math.floor(angle / (2.0 * Math.PI) + 0.5));
                        break;
                    default:
                        sample = Math.sin(angle);
                }
                
                // Enveloppe ADSR simple (fade out)
                double envelope = 1.0;
                if (i > numSamples * 0.8) {
                    envelope = 1.0 - (i - numSamples * 0.8) / (numSamples * 0.2);
                }
                
                buffer[i] = (byte) (sample * 127.0 * envelope);
            }
            
            // Créer le fichier WAV
            String path = "src/main/resources/sounds/" + filename + ".wav";
            File file = new File(path);
            file.getParentFile().mkdirs();
            
            AudioFormat format = new AudioFormat(SAMPLE_RATE, 8, 1, true, false);
            ByteArrayInputStream bais = new ByteArrayInputStream(buffer);
            AudioInputStream ais = new AudioInputStream(bais, format, buffer.length);
            AudioSystem.write(ais, AudioFileFormat.Type.WAVE, file);
            
            System.out.println("✅ Generated: " + filename + ".wav");
            
        } catch (Exception e) {
            System.err.println("❌ Error generating " + filename + ": " + e.getMessage());
        }
    }
    
    /**
     * Génère tous les sons de base du jeu
     */
    public static void generateAllGameSounds() {
        System.out.println("🎵 Generating game sounds...\n");
        
        // Tir joueur - court et aigu
        generateSound("shoot", 800, 0.1, "square");
        
        // Tir alien - plus grave
        generateSound("alien_shoot", 400, 0.15, "sawtooth");
        
        // Explosion petite
        generateSound("explosion_small", 200, 0.2, "sawtooth");
        
        // Explosion moyenne
        generateSound("explosion_medium", 150, 0.3, "sawtooth");
        
        // Explosion grande (boss)
        generateSound("explosion_large", 100, 0.5, "sawtooth");
        
        // Power-up - son positif
        generateSound("powerup", 600, 0.2, "sine");
        
        // Shield hit - son métallique
        generateSound("shield_hit", 1000, 0.1, "square");
        
        // Vie perdue - son négatif descendant
        generateSound("life_lost", 300, 0.4, "sawtooth");
        
        // Niveau terminé - son victorieux
        generateSound("level_complete", 500, 0.5, "sine");
        
        // Game over - son grave et long
        generateSound("game_over", 150, 0.8, "sawtooth");
        
        // Boss apparition - son menaçant
        generateSound("boss_appear", 250, 0.6, "sawtooth");
        
        // Menu sélection
        generateSound("menu_select", 600, 0.15, "sine");
        
        System.out.println("\n✅ All sounds generated successfully!");
        System.out.println("📁 Check: src/main/resources/sounds/");
    }
    
    /**
     * Méthode principale pour générer les sons
     * Exécutez cette classe une fois pour créer tous les fichiers
     */
    public static void main(String[] args) {
        System.out.println("═══════════════════════════════════════");
        System.out.println("  Space Invaders - Sound Generator");
        System.out.println("═══════════════════════════════════════\n");
        
        generateAllGameSounds();
        
        System.out.println("\n🎮 You can now run your game with sounds!");
        System.out.println("═══════════════════════════════════════");
    }
}