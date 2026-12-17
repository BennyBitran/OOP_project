# Arkanoid — Object-Oriented Java Game

A complete multi-level Arkanoid arcade game implemented in Java (`biuoop-1.4`), demonstrating clean Object-Oriented Design patterns including **Observer (`HitListener` / `HitNotifier`)**, **Decorator (`KeyPressStoppableAnimation`)**, **Strategy (`LevelInformation`)**, and a decoupled **60 FPS Animation Loop**.

![Arkanoid 4 Levels Showcase](assets/levels_showcase.png)

## Architecture & Design Patterns

- **Collision & Physics (`Collidable`, `GameEnvironment`, `Line`, `Rectangle`, `Ball`, `Paddle`):** Swept trajectory collision detection against the nearest intersecting edge, plus segmented 5-zone paddle rebound angles (`300°`, `330°`, `0°`, `30°`, `60°`).
- **Observer Pattern (`HitNotifier`, `HitListener`, `BlockRemover`, `BallRemover`, `ScoreTrackingListener`):** Decouples block destruction, death-region ball removal, and live score updates (`+5` per block, `+100` level-clear bonus) from collision physics.
- **Animation State Machine (`Animation`, `AnimationRunner`, `CountdownAnimation`, `PauseScreen`, `EndScreen`, `KeyPressStoppableAnimation`):** Cleanly drives 3-2-1 level countdowns, `P`-key pausing, and win/game-over screens.
- **4 Hand-Crafted Levels (`LevelInformation`):**
  1. `Direct Hit` — Single bullseye target with crosshair backdrop.
  2. `Wide Easy` — 10 balls, wide paddle, 15 rainbow blocks, sunburst backdrop.
  3. `Green 3` — Stepped 5-row pyramid (40 blocks) over a nocturnal tower silhouette.
  4. `Final Four` — 7×15 block wall (105 blocks) with 3 balls under rainclouds.

## Quick Start

### Windows
```bat
run.bat
```
Or pass specific level numbers (`1`–`4`) as arguments:
```bat
run.bat 1 3 4
```

### Manual Compile & Run (Cross-Platform)
```bash
mkdir -p bin
javac -encoding UTF-8 -cp biuoop-1.4.jar -d bin src/*.java
java -cp "bin:biuoop-1.4.jar" ArkanoidGame   # use ; instead of : on Windows
```

## Controls
- **Left / Right Arrows:** Move paddle
- **P:** Pause game (press **Space** to resume)
- **Space:** Dismiss end screen
