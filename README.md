# 🚀 Space Invaders - Architecture avec Design Patterns

[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://www.oracle.com/java/)
[![JavaFX](https://img.shields.io/badge/JavaFX-21-blue.svg)](https://openjfx.io/)
[![Design Patterns](https://img.shields.io/badge/Patterns-7-green.svg)](https://refactoring.guru/design-patterns)
[![License](https://img.shields.io/badge/License-Academic-yellow.svg)](#)

> Implémentation moderne du classique **Space Invaders** démontrant l'application de **7 Design Patterns** dans le développement de jeux vidéo.

![Space Invaders Banner](docs/banner.png)

---

## 📝 Description

Ce projet réinvente le jeu arcade classique Space Invaders en appliquant une **architecture logicielle robuste** basée sur les design patterns du Gang of Four. 

Développé dans le cadre du module **Design Patterns**, il illustre comment les patrons de conception permettent de créer un code **maintenable**, **extensible** et **testable**.

### ✨ Points Forts

- ✅ **7 Design Patterns** du GoF implémentés
- ✅ **Architecture propre** et modulaire (8 packages)
- ✅ **~3500+ lignes de code** Java documenté
- ✅ **Système audio complet** (12 effets sonores)
- ✅ **Progression dynamique** avec boss tous les 5 niveaux
- ✅ **Système de combos** et multiplicateurs
- ✅ **Effets visuels** (particules, explosions)
- ✅ **Logging détaillé** pour debug et analyse

---

## 🎮 Fonctionnalités

### Gameplay
- 🎯 **Combat spatial** : Éliminez les vagues d'aliens
- 🌟 **Power-ups variés** : Shield, Double Shot, Speed Boost, Rapid Fire, Nuke, Time Slow...
- 👾 **Boss épiques** : 3 types de boss avec stratégies différentes (Mothership, Destroyer, Dreadnought)
- 📈 **Progression** : Difficulté croissante avec patterns d'aliens variés (Standard, V-Shape, Diamond, Wave)
- 🏆 **Système de combos** : Multiplicateurs de score jusqu'à x3

### Interface
- 📺 **États multiples** : Menu, Jeu, Pause, Game Over, Victory
- 🎨 **HUD dynamique** : Score, vies, niveau, combos, power-ups actifs
- 🔊 **Audio immersif** : Musique de fond + effets sonores
- ⚙️ **Contrôles configurables** : Toggle son/musique (S/M)

### Technique
- 📊 **Logs détaillés** : Traçabilité complète dans `game.log`
- 💾 **Gestion mémoire** : Nettoyage automatique des entités
- ⚡ **Performance** : 60 FPS stable avec delta time
- 🔄 **Hot reload** : Changement d'état sans redémarrage

---

## 🏗️ Architecture - 7 Design Patterns

### 1. 🔴 **Singleton Pattern** ⭐⭐⭐
> *Une seule instance, accès global*

**Implémentation** : `com.spaceinvaders.core`, `com.spaceinvaders.ui`, `com.spaceinvaders.utils`

| Classe | Responsabilité |
|--------|----------------|
| `GameManager` | Orchestration globale du jeu |
| `LevelManager` | Gestion des niveaux et progression |
| `ScoreManager` | Système de score et combos |
| `SoundManager` | Gestion audio (sons + musique) |
| `Logger` | Système de logging centralisé |

**Pourquoi ?** Évite la duplication et fournit un point d'accès unique aux gestionnaires critiques.

---

### 2. 🔵 **State Pattern** ⭐⭐⭐
> *Change le comportement selon l'état*

**Implémentation** : `com.spaceinvaders.states`

```
MenuState → PlayingState ↔ PausedState
              ↓
     GameOverState / VictoryState
```

| État | Comportement |
|------|--------------|
| `MenuState` | Navigation menu, options audio |
| `PlayingState` | Gameplay principal, gestion entités |
| `PausedState` | Pause avec overlay, musique suspendue |
| `GameOverState` | Affichage score final, restart |
| `VictoryState` | Célébration, passage niveau suivant |

**Pourquoi ?** Sépare la logique de chaque état, facilite l'ajout de nouveaux états.

---

### 3. 🟡 **Composite Pattern** ⭐⭐⭐
> *Structure hiérarchique d'objets*

**Implémentation** : `com.spaceinvaders.composite`

```
AlienFormation (Composite)
    ├── Alien (Leaf)
    ├── Alien (Leaf)
    └── Alien (Leaf)
```

**Classes** :
- `GameComponent` (Interface) : Contrat commun
- `AlienFormation` (Composite) : Gère un groupe d'aliens
- `Alien` (Leaf) : Alien individuel

**Avantages** :
- Traite un groupe d'aliens comme une seule entité
- Opérations en masse (déplacement, collision, destruction)
- Facilite l'ajout de formations complexes

---

### 4. 🟢 **Factory Pattern** ⭐⭐⭐
> *Création d'objets sans exposer la logique*

**Implémentation** : `com.spaceinvaders.factories`

| Factory | Crée | Méthodes |
|---------|------|----------|
| `AlienFactory` | Aliens (Squid, Crab, Octopus) | `createAlien(row, x, y)` |
| `ProjectileFactory` | Projectiles (joueur, aliens) | `createPlayerBullet()`, `createAlienBullet()` |
| `PowerUpFactory` | Power-ups (4 types + 6 avancés) | `createRandomPowerUp()`, `createShield()` |

**Pourquoi ?** Centralise la création, facilite l'ajout de nouveaux types.

---

### 5. 🟣 **Strategy Pattern** ⭐⭐⭐
> *Algorithmes interchangeables*

**Implémentation** : `com.spaceinvaders.entities` (Boss + Strategies)

```java
interface BossStrategy {
    void update(Boss boss, double deltaTime);
    void executeSpecialAttack(Boss boss);
}

Boss → BossStrategy
       ├── MothershipStrategy (tir en éventail)
       ├── DestroyerStrategy (missiles rotatifs)
       └── DreadnoughtStrategy (onde de choc)
```

**Comportements** :
- **Mothership** : Tir en éventail 3 projectiles, spawn mini-aliens
- **Destroyer** : Tir rotatif 5 projectiles, missiles guidés
- **Dreadnought** : Barrage 7 projectiles, onde de choc destructrice

**Pourquoi ?** Permet de varier le comportement des boss sans changer leur classe.

---

### 6. 🟠 **Observer Pattern** ⭐⭐
> *Notifications automatiques*

**Implémentation** : `com.spaceinvaders.core` (ScoreManager + Observers)

```java
ScoreManager (Subject)
    ↓ notifyObservers()
HUD, UI Elements (Observers)
    ↓ onScoreChanged()
Mise à jour automatique
```

**Flux** :
1. Alien détruit → `ScoreManager.addKill()`
2. Score calculé avec combo/multiplicateur
3. Tous les observers notifiés automatiquement
4. HUD se met à jour en temps réel

**Pourquoi ?** Découplage entre la logique métier et l'affichage.

---

### 7. 🔶 **Decorator Pattern** ⭐⭐
> *Ajout dynamique de capacités*

**Implémentation** : `com.spaceinvaders.entities` (Player + PowerUps)

```java
Player (base)
  + PowerUp (decorator)
    → Player avec nouvelles capacités
```

**Power-ups disponibles** :

| Type | Effet | Durée |
|------|-------|-------|
| 🛡️ Shield | Protection temporaire | 5s |
| 🔫 Double Shot | Tire 3 projectiles | 8s |
| ⚡ Speed Boost | Vitesse x1.5 | 5s |
| 🔥 Rapid Fire | Cooldown réduit | Variable |
| 💣 Nuke | Détruit tous les aliens | Instantané |
| ⏱️ Time Slow | Ralentit le temps | 5s |

**Pourquoi ?** Ajoute des capacités sans modifier la classe Player.

---

## 📊 Statistiques du Projet

| Métrique | Valeur |
|----------|--------|
| **Lignes de code** | ~3500+ |
| **Classes** | 57 |
| **Interfaces** | 5 |
| **Enums** | 5 |
| **Packages** | 8 |
| **Design Patterns** | 7 |
| **Effets sonores** | 12 |
| **Types d'aliens** | 3 + 3 boss |
| **Power-ups** | 10 (4 basiques + 6 avancés) |

---

## 🚀 Installation et Exécution

### Prérequis

```bash
Java JDK 21 (LTS)
JavaFX 21
Maven 3.8+
```

### Méthode 1 : Clone et exécution rapide

```bash
# Cloner le dépôt
git clone https://github.com/votre-username/space-invaders-patterns.git
cd space-invaders-patterns

# Compiler et lancer
mvn clean javafx:run
```

### Méthode 2 : Génération JAR exécutable

```bash
# Créer le JAR
mvn clean package

# Exécuter
java --module-path /path/to/javafx-sdk/lib \
     --add-modules javafx.controls,javafx.media \
     -jar target/space-invaders-1.0.0.jar
```

### Méthode 3 : IDE (IntelliJ IDEA / Eclipse)

1. Ouvrir le projet Maven
2. Configurer JavaFX SDK
3. Lancer `Main.java`

---

## 🎯 Contrôles du Jeu

### En Jeu
| Touche | Action |
|--------|--------|
| `←` `→` | Déplacer le vaisseau |
| `ESPACE` | Tirer |
| `P` | Mettre en pause |

### Menu
| Touche | Action |
|--------|--------|
| `ESPACE` | Démarrer |
| `S` | Toggle effets sonores (ON/OFF) |
| `M` | Toggle musique (ON/OFF) |
| `ESC` | Quitter |

### Pause
| Touche | Action |
|--------|--------|
| `P` | Reprendre |
| `ESC` | Retour au menu |

---

## 📁 Structure du Projet

```
space-invaders/
├── src/main/
│   ├── java/com/spaceinvaders/
│   │   ├── Main.java                    # Point d'entrée
│   │   ├── core/                        # ⚙️ Cœur du jeu
│   │   │   ├── GameManager.java         # 🔴 Singleton
│   │   │   ├── LevelManager.java        # 🔴 Singleton
│   │   │   ├── ScoreManager.java        # 🔴 Singleton + 🟠 Observer
│   │   │   ├── GameLoop.java
│   │   │   ├── Constants.java
│   │   │   ├── LevelConfig.java
│   │   │   ├── AlienPattern.java
│   │   │   └── ScoreObserver.java       # 🟠 Observer
│   │   ├── states/                      # 🔵 State Pattern
│   │   │   ├── GameState.java
│   │   │   ├── MenuState.java
│   │   │   ├── PlayingState.java
│   │   │   ├── PausedState.java
│   │   │   ├── GameOverState.java
│   │   │   └── VictoryState.java
│   │   ├── entities/                    # 🎮 Entités
│   │   │   ├── GameObject.java
│   │   │   ├── Player.java              # 🔶 Decorator (base)
│   │   │   ├── Alien.java               # 🟡 Composite (leaf)
│   │   │   ├── Boss.java                # 🟣 Strategy (context)
│   │   │   ├── BossStrategy.java        # 🟣 Strategy (interface)
│   │   │   ├── MothershipStrategy.java  # 🟣 Strategy
│   │   │   ├── DestroyerStrategy.java   # 🟣 Strategy
│   │   │   ├── DreadnoughtStrategy.java # 🟣 Strategy
│   │   │   ├── Projectile.java
│   │   │   ├── PowerUp.java             # 🔶 Decorator
│   │   │   └── AdvancedPowerUp.java     # 🔶 Decorator
│   │   ├── composite/                   # 🟡 Composite Pattern
│   │   │   ├── GameComponent.java
│   │   │   └── AlienFormation.java
│   │   ├── factories/                   # 🟢 Factory Pattern
│   │   │   ├── AlienFactory.java
│   │   │   ├── ProjectileFactory.java
│   │   │   └── PowerUpFactory.java
│   │   ├── effects/                     # ✨ Effets visuels
│   │   │   ├── ParticleSystem.java
│   │   │   └── ParticleEmitter.java
│   │   ├── ui/                          # 🎨 Interface
│   │   │   ├── GameScene.java
│   │   │   ├── SoundManager.java        # 🔴 Singleton
│   │   │   ├── SimpleSoundGenerator.java
│   │   │   ├── HUD.java
│   │   │   ├── MenuRenderer.java
│   │   │   ├── GameRenderer.java
│   │   │   └── ParticleEffect.java
│   │   └── utils/                       # 🛠️ Utilitaires
│   │       └── Logger.java              # 🔴 Singleton
│   └── resources/
│       ├── sounds/                      # 🔊 Effets sonores (12 fichiers)
│       │   ├── shoot.wav
│       │   ├── explosion_*.wav
│       │   ├── powerup.wav
│       │   └── ...
│       └── music/                       # 🎵 Musiques (optionnel)
│           ├── menu.mp3
│           └── gameplay.mp3
├── docs/
│   ├── class-diagram.png               # 📊 Diagramme UML
│   ├── patterns-explanation.md         # 📚 Documentation patterns
│   └── demo-script.md                  # 🎬 Script de démo
├── pom.xml                             # Maven configuration
├── README.md                           # 📖 Ce fichier
└── game.log                            # 📝 Logs d'exécution
```

---

## 📊 Diagrammes UML

### Vue d'ensemble
![Architecture complète](docs/class-diagram-complete.png)

### Par Design Pattern
- [Singleton Pattern](docs/patterns/singleton.png)
- [State Pattern](docs/patterns/state.png)
- [Composite Pattern](docs/patterns/composite.png)
- [Factory Pattern](docs/patterns/factory.png)
- [Strategy Pattern](docs/patterns/strategy.png)
- [Observer Pattern](docs/patterns/observer.png)
- [Decorator Pattern](docs/patterns/decorator.png)

---

## 📝 Système de Logging

Tous les événements sont tracés dans `game.log` :

```log
[2025-01-15 14:23:45] [INFO] Logger initialized
[2025-01-15 14:23:45] [INFO] GameManager initialized
[2025-01-15 14:23:45] [STATE] Game: -> MENU
[2025-01-15 14:23:47] [AUDIO] SoundManager initialized
[2025-01-15 14:23:47] [AUDIO] Playing music: menu
[2025-01-15 14:23:50] [STATE] Game: MENU -> PLAYING
[2025-01-15 14:23:50] [LEVEL] Loading level 1
[2025-01-15 14:23:50] [LEVEL] Level 1: Speed=35.0, Rows=2, Cols=5, Boss=false
[2025-01-15 14:23:52] [FACTORY] Created SQUID alien at (100.0,80.0)
[2025-01-15 14:23:55] [GAME] Player shot
[2025-01-15 14:23:56] [SCORE] Kill! +30 points (x1.0) - Combo: 1
[2025-01-15 14:23:57] [SCORE] Kill! +33 points (x1.1) - Combo: 2
[2025-01-15 14:24:00] [DECORATOR] ShieldDecorator applied to Player
[2025-01-15 14:24:05] [AUDIO] Playing sound: EXPLOSION_MEDIUM
[2025-01-15 14:24:10] [LEVEL] All aliens destroyed! Level 1 complete!
[2025-01-15 14:24:10] [AUDIO] Playing sound: LEVEL_COMPLETE
```

---

## 🎓 Contexte Académique

### Projet
- **Module** : Design Patterns
- **Enseignant** : Haythem Ghazouani
- **Année académique** : 2024-2025
- **Institution** : Polytech INTL

### Équipe de Développement

| Membre | Rôle |
|--------|------|
| **Emna Belkahla** | Architecture globale, State Pattern, Singleton Pattern |
| **Dorra Belkahla** | Decorator Pattern, Gameplay, Power-ups système |
| **Houssem Messaoudi** | Factory Pattern, Composite Pattern, Boss système |
| **Inès Fehri** | Interface graphique, Effects, Audio système |

### Objectifs Pédagogiques Atteints

✅ Comprendre et implémenter 7 design patterns du GoF  
✅ Créer une architecture logicielle maintenable  
✅ Appliquer les principes SOLID  
✅ Gérer un projet en équipe avec Git  
✅ Documenter le code et l'architecture  
✅ Réaliser une présentation technique  

---

## 📚 Références et Ressources

### Design Patterns
- [Design Patterns: Elements of Reusable Object-Oriented Software](https://en.wikipedia.org/wiki/Design_Patterns) (Gang of Four)
- [Refactoring Guru - Design Patterns](https://refactoring.guru/design-patterns)
- [Head First Design Patterns](https://www.oreilly.com/library/view/head-first-design/0596007124/)

### Développement de Jeux
- [Game Programming Patterns](https://gameprogrammingpatterns.com/)
- [JavaFX Documentation](https://openjfx.io/)
- [JavaFX Game Development](https://github.com/AlmasB/FXGL)

### Outils
-
- [Maven](https://maven.apache.org/) - Gestion de dépendances
- [Git](https://git-scm.com/) - Contrôle de version

---

## 🐛 Problèmes Connus et Solutions

### Problème : JavaFX non trouvé
```bash
Error: JavaFX runtime components are missing
```
**Solution** : Ajoutez le module-path JavaFX
```bash
java --module-path /path/to/javafx-sdk/lib \
     --add-modules javafx.controls,javafx.media \
     -jar space-invaders.jar
```

### Problème : Pas de son
**Solution** : Exécutez `SimpleSoundGenerator` pour générer les sons
```bash
java com.spaceinvaders.ui.SimpleSoundGenerator
```

### Problème : Niveau 3 sauté
**Solution** : Utilisez la version corrigée de `LevelManager.java` (boss tous les 5 niveaux)

---

## 🔮 Améliorations Futures

### Court Terme
- [ ] Sauvegarde du high score (persistance)
- [ ] Plus de types d'aliens (6-8 types)
- [ ] Niveaux bonus avec défis spéciaux
- [ ] Animations d'explosion améliorées
- [ ] Mode plein écran

### Moyen Terme
- [ ] Builder Pattern pour création de niveaux personnalisés
- [ ] Command Pattern pour système de replay
- [ ] Memento Pattern pour save/load
- [ ] Achievements et déblocables
- [ ] Multijoueur local (2 joueurs)

### Long Terme
- [ ] Mode en ligne multijoueur
- [ ] Éditeur de niveaux
- [ ] Modes de jeu alternatifs (Survival, Time Attack)
- [ ] Support manette/gamepad
- [ ] Intégration Steam/itch.io

---

## 📄 Licence

Ce projet est développé dans un **cadre éducatif** et n'est pas destiné à un usage commercial.

Les assets graphiques et sonores sont soit créés par l'équipe, soit issus de sources libres de droits.

---

## 🙏 Remerciements

- **Haythem Ghazouani** - Enseignant, pour son cours sur les Design Patterns
- **Polytech INTL** - Pour le cadre académique
- **Gang of Four** - Pour les fondations des design patterns
- **Communauté JavaFX** - Pour la documentation et les exemples
- **Freesound.org** - Pour les effets sonores libres de droits

---



<div align="center">

### 🎮 Bon jeu et que la force des Design Patterns soit avec vous ! 🚀



</div>