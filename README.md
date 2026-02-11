# CraftpickTwist

Plugin Minecraft Spigot 1.8.8 ajoutant des "twists" aléatoires compatibles avec BedWars1058.

## Twists inclus

- **SPEED** : Speed I permanent
- **JUMP** : Jump I permanent  
- **NO_REGEN** : Bloque la régénération naturelle
- **DOUBLE_DAMAGE** : Dégâts x2 sur EntityDamageByEntityEvent
- **LOW_GRAVITY** : Effet basse gravité + dégâts de chute réduits

## Compilation

```bash
mvn clean package
```

Le jar sera généré dans `target/craftpick-twist-1.0.0.jar`.

## Installation

1. Placer le jar dans `plugins/`
2. Redémarrer le serveur
3. Configurer `plugins/CraftpickTwist/config.yml` si besoin

## Configuration par défaut

```yaml
enabled: true
apply:
  mode: BEDWARS_ONLY  # ou ALWAYS
  world-whitelist: []
  world-blacklist: []
twist:
  choose: RANDOM
  announce: true
  random-pool:
    - SPEED
    - JUMP
    - NO_REGEN
    - DOUBLE_DAMAGE
    - LOW_GRAVITY
```

## Commandes

- `/twist list` : Liste les twists disponibles
- `/twist start <TYPE>` : Démarre un twist spécifique
- `/twist stop` : Arrête le twist actif
- `/twist status` : Affiche l'état actuel
- `/twist reroll` : Relance un twist aléatoire

Permission : `twist.admin` (op par défaut)

## Intégration BedWars1058

Le plugin détecte automatiquement BedWars1058 et lance un twist aléatoire au début de chaque partie via `GameStateChangeEvent`. Si BedWars1058 n'est pas présent, vous pouvez toujours utiliser les commandes manuellement.

## Compatibilité

- **Serveur** : Spigot 1.8.8
- **Dépendance** : BedWars1058 (optionnel, soft-depend)
- **Java** : 1.8+

## Structure du code

```
src/main/java/fr/craftpick/twist/
├── CraftpickTwistPlugin.java     # Main class
├── bedwars/
│   └── BedWarsHook.java          # Hook BedWars1058 via réflexion
├── commands/
│   └── TwistCommand.java         # Commandes /twist
└── core/
    ├── Twist.java                 # Interface twist
    ├── TwistType.java            # Enum des types
    ├── TwistContext.java         # Contexte d'exécution
    ├── TwistManager.java         # Gestionnaire principal
    ├── TwistRegistry.java        # Registre des twists
    └── twists/                   # Implémentations
        ├── SpeedTwist.java
        ├── JumpTwist.java
        ├── NoRegenTwist.java
        ├── DoubleDamageTwist.java
        └── LowGravityTwist.java
```

## Notes techniques

- Hook BedWars1058 sans dépendance compile-time via réflexion
- Compatible 1.8.8 (pas de streams API, pas de `api-version` dans plugin.yml)
- Gestion automatique des effets sur join/changement de monde
- Configuration YAML pour personnaliser les twists et modes d'application
