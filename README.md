# Pac-Man

A terminal Pac-Man-style game written in Java, built by hand as a practice project
for object-oriented design, game logic and design patterns.

## Goals

- MVP: real-time game in the terminal, focused on game logic.
- Keep logic separate from input and rendering, so a graphical version can be
  added later without touching the core.
- Practice patterns such as Strategy, State and Observer.

## Requirements

- Java 27 (`JAVA_HOME` must point to it, Maven uses it)
- Maven 3.9+

## Build and run

```
mvn compile exec:java -Dexec.mainClass=Main
```
