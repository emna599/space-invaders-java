# Space Invaders - Design Patterns Project

## 📝 Description

Implémentation du jeu classique **Space Invaders** en Java avec JavaFX, démontrant l'application de 6 Design Patterns dans un contexte de développement de jeu vidéo.

Ce projet a été réalisé dans le cadre du module **Design Patterns** pour illustrer l'utilisation pratique des patrons de conception.

## 🎮 Fonctionnalités

- **Gameplay classique** : Déplacez votre vaisseau et éliminez les vagues d'aliens
- **Système de power-ups** : Shield, Double Shot, Speed Boost, Rapid Fire
- **Système de scoring** : Points selon le type d'alien détruit
- **Plusieurs niveaux** : Difficulté croissante
- **Interface complète** : Menu, pause, game over, victoire
- **Logging détaillé** : Traçabilité de tous les événements importants

## 🏗️ Design Patterns Implémentés

### 1. **State Pattern** (Obligatoire)
- **Localisation** : `com.spaceinvaders.states`
- **Classes** : `GameState`, `MenuState`, `PlayingState`, `PausedState`, `GameOverState`, `VictoryState`
- **Usage** : Gestion des différents états du jeu avec transitions fluides

### 2. **Decorator Pattern** (Obligatoire)
- **Localisation** : `com.spaceinvaders.decorators` + `Player.java`
- **Classes** : `PlayerDecorator`, `ShieldDecorator`, `DoubleShotDecorator`, `SpeedBoostDecorator`, `RapidFireDecorator`
- **Usage** : Ajout dynamique de capacités au joueur via power-ups

### 3. **Composite Pattern** (Obligatoire)
- **Localisation** : `com.spaceinvaders.composite`
- **Classes** : `GameComponent`, `AlienFormation`
- **Usage** : Structure hiérarchique pour gérer les formations d'aliens

### 4. **Factory Pattern** (Additionnel)
- **Localisation** : `com.spaceinvaders.factories`
- **Classes** : `AlienFactory`, `ProjectileFactory`, `PowerUpFactory`
- **Usage** : Création centralisée des entités de jeu

### 5. **Observer Pattern** (Bonus)
- **Localisation** : Implémenté dans `GameManager`
- **Usage** : Système d'événements pour score et notifications

### 6. **Singleton Pattern** (Bonus)
- **Localisation** : `GameManager`, `Logger`, `SoundManager`
- **Usage** : Gestionnaires uniques accessibles globalement

## 🚀 Installation et Exécution

### Prérequis
- **JDK 17** ou supérieur
- **Maven 3.6+**
- **JavaFX 21**

### Compilation

```bash
# Cloner le dépôt
git clone https://github.com/votre-username/space-invaders.git
cd space-invaders

# Compiler avec Maven
mvn clean install

# Ou avec le plugin JavaFX
mvn clean javafx:run
```

### Exécution

```bash
# Méthode 1 : Via Maven
mvn javafx:run

# Méthode 2 : Via le JAR
java -jar target/space-invaders-patterns-1.0.0.jar

# Méthode 3 : Avec module-path (si nécessaire)
java --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.media -jar target/space-invaders-patterns-1.0.0.jar
```

## 🎯 Contrôles

| Touche | Action |
|--------|--------|
| ← → | Déplacer le vaisseau |
| ESPACE | Tirer |
| P | Pause |
| ESC | Menu principal / Quitter |

## 📁 Structure du Projet

```
src/main/java/com/spaceinvaders/
├── Main.java                    # Point d'entrée
├── core/                        # Cœur du jeu
│   ├── GameManager.java         # Singleton
│   ├── GameLoop.java
│   └── Constants.java
├── states/                      # State Pattern
│   ├── GameState.java
│   ├── MenuState.java
│   ├── PlayingState.java
│   ├── PausedState.java
│   ├── GameOverState.java
│   └── VictoryState.java
├── entities/                    # Entités du jeu
│   ├── GameObject.java
│   ├── Player.java
│   ├── Alien.java
│   ├── Projectile.java
│   └── PowerUp.java
├── decorators/                  # Decorator Pattern
│   ├── PlayerDecorator.java
│   ├── ShieldDecorator.java
│   ├── DoubleShotDecorator.java
│   ├── SpeedBoostDecorator.java
│   └── RapidFireDecorator.java
├── composite/                   # Composite Pattern
│   ├── GameComponent.java
│   └── AlienFormation.java
├── factories/                   # Factory Pattern
│   ├── AlienFactory.java
│   ├── ProjectileFactory.java
│   └── PowerUpFactory.java
├── ui/                          # Interface graphique
│   ├── GameScene.java
│   ├── HUD.java
│   ├── MenuRenderer.java
│   ├── GameRenderer.java
│   └── ParticleEffect.java
└── utils/                       # Utilitaires
    └── Logger.java              # Singleton
```

## 📊 Diagramme UML

Le diagramme de classes complet est disponible dans le fichier `docs/class-diagram.png`

## 📝 Système de Logging

Tous les événements importants sont tracés dans le fichier `game.log` :

```log
[2024-12-21 14:23:45] [INFO] Game started
[2024-12-21 14:23:47] [STATE] Game: MENU -> PLAYING
[2024-12-21 14:23:52] [DECORATOR] ShieldDecorator applied to Player
[2024-12-21 14:24:05] [FACTORY] Created SQUID alien at (100,80)
[2024-12-21 14:24:10] [SCORE] Score: 30 (+30)
```

## 👥 Équipe

- **Emna Belkahla** - Architecture & State Pattern
- **Dorra Belkahla** - Decorators & Gameplay
- **Houssem Messoad ** - Factories & Composite
- **Ines Fehri** - Interface graphique & UI

## 🎓 Contexte Académique

**Projet** : Module Design Patterns  
**Enseignant** : Haythem Ghazouani  
**Année** : 2025-2026  
**Institution** : Polytech INTL

## 📚 Références

- [Refactoring Guru - Design Patterns](https://refactoring.guru/design-patterns)
- [JavaFX Documentation](https://openjfx.io/)
- [Game Programming Patterns](https://gameprogrammingpatterns.com/)

## 📄 Licence

Ce projet est réalisé dans un cadre éducatif.

## 🐛 Problèmes Connus

- Les sons nécessitent des fichiers audio dans `resources/sounds/`
- Le JAR exécutable peut nécessiter la configuration du module-path JavaFX

## 🔮 Améliorations Futures

- [ ] Ajout de boss à la fin de chaque niveau
- [ ] High scores persistants
- [ ] Effets sonores complets
- [ ] Animations d'explosion améliorées
- [ ] Mode multijoueur local

---

**Bon jeu ! 🚀👾**
-->