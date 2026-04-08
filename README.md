# Conway's Game of Life

A smooth Java/Swing animation of [Conway's Game of Life](https://en.wikipedia.org/wiki/Conway%27s_Game_of_Life) — a cellular automaton devised by mathematician John Conway.

Built as a weekend project to learn Java GUI programming with Swing.

![Game of Life Screenshot](image.png)

## Features

- Smooth 60 FPS animation with customizable speed
- Fullscreen mode for immersive viewing
- Generation counter and reset button
- Toroidal wrapping (edges connect to opposite edges)
- Dark theme with easy-on-the-eyes color palette

## Controls

| Control | Action |
|---------|--------|
| **Reset** button | Resets the grid with new random seed |

The simulation starts automatically and runs continuously.

## The Rules

Each cell on a 2D grid is either **alive** or **dead**. Every generation, all cells update simultaneously based on their 8 neighbors:

| Condition | Result |
|-----------|--------|
| Live cell with < 2 neighbors | Dies (underpopulation) |
| Live cell with 2-3 neighbors | Survives |
| Live cell with > 3 neighbors | Dies (overpopulation) |
| Dead cell with exactly 3 neighbors | Becomes alive (reproduction) |

## Build & Run

```bash
# Compile
javac -d out src/*.java

# Run
java -cp out Main
```

**Requirements:** Java 11 or higher

## Project Structure

| File | Purpose |
|------|---------|
| `Main.java` | Entry point, JFrame setup, UI controls |
| `GamePanel.java` | Rendering canvas, animation timer |
| `GameOfLife.java` | Grid logic, rules engine, generation counter |

## Tech Stack

- **Language:** Java 11+
- **GUI Framework:** Swing + AWT
- **Build:** Plain `javac` (no dependencies)

