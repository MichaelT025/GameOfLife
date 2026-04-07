# Conway's Game of Life

A Java animation implementation of Conway's Game of Life.
Wanted to animate it as a fun little project to learn more about Java and Swing.


## Rules

Each cell on a 2D grid is either alive or dead. Every generation, the following
rules are applied to all cells simultaneously:

1. A live cell with fewer than 2 live neighbours dies (underpopulation)
2. A live cell with 2 or 3 live neighbours survives
3. A live cell with more than 3 live neighbours dies (overpopulation)
4. A dead cell with exactly 3 live neighbours becomes alive (reproduction)

## Build & Run

```bash
javac -d out src/*.java
java -cp out Main
```

Requires Java 11+.

## Project Structure

```
src/
  Main.java        -- entry point, sets up the window
  GamePanel.java   -- JPanel subclass, handles rendering and the animation timer
  GameOfLife.java  -- grid logic, rules, tick
```
