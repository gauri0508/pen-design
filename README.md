# Pen: A Flexible Writing Instrument Design System

A Java project that models writing instruments using composition, the Strategy pattern, and the Decorator pattern. Each pen is assembled from interchangeable components: a writing strategy, a start/close mechanism, and a refill system. Components are defined through interfaces, making the system straightforward to extend without modifying existing code. The design also supports non-pen instruments like Pencil and optional features like Grip.

## Architecture

The project follows a component-based architecture where the `Pen` class acts as the central orchestrator. It delegates all behavior to its composed strategy objects:

- `WritingStrategy` defines how the pen writes (ballpoint, gel, fountain ink)
- `StartCloseStrategy` defines how the pen opens and closes (cap, click mechanism)
- `RefillStrategy` defines how the pen gets new ink (cartridge swap, ink bottle dip)

A top-level `WritingInstrument` interface allows the system to accommodate instruments beyond pens. `Pencil` implements this interface directly since it only needs to write — no refill or start/close required.

`GripDecorator` wraps any `WritingInstrument` to add grip comfort without touching existing classes.

## Design Patterns

| Pattern | Where | Purpose |
|---------|-------|---------|
| Strategy | `WritingStrategy`, `RefillStrategy`, `StartCloseStrategy` interfaces | Swap behaviors at construction time |
| Decorator | `GripDecorator` | Add grip feature to any writing instrument without modifying existing classes |
| Composition | `Pen` class | Assemble behavior from parts, not inheritance |

## Project Structure

```
src/com/lld/pen/
|-- Main.java                              Entry point and demo
|-- model/
|   |-- WritingInstrument.java             Interface for all writing instruments
|   |-- Pen.java                           Core pen class (orchestrator)
|   +-- Pencil.java                        Simple writing instrument, no refill or mechanism
|-- strategy/
|   |-- writing/                           Writing strategy implementations
|   |   |-- WritingStrategy.java           Interface
|   |   |-- BallPointWritingStrategy.java
|   |   |-- GelWritingStrategy.java
|   |   +-- InkWritingStrategy.java
|   |-- refill/                            Refill strategy implementations
|   |   |-- RefillStrategy.java            Interface
|   |   |-- StandardRefillStrategy.java
|   |   +-- InkBottleRefillStrategy.java
|   +-- startclose/                        Open/close mechanism implementations
|       |-- StartCloseStrategy.java        Interface
|       |-- CapStrategy.java
|       +-- ClickStrategy.java
+-- decorator/
    +-- GripDecorator.java                 Adds grip to any WritingInstrument
```

## The Pen Class

The `Pen` class holds references to its three strategy objects and tracks whether it is currently open. It exposes four operations:

| Method | What it does |
|--------|-------------|
| `start()` | Opens the pen through its start/close mechanism |
| `write(text)` | Writes text using the current writing strategy and ink color (only works if open) |
| `refill(color)` | Swaps the ink color through the refill strategy |
| `close()` | Closes the pen through its start/close mechanism |

Writing while the pen is closed prints an error message instead of producing output.

## Build and Run

Compile:

```bash
javac -d out src/com/lld/pen/**/*.java src/com/lld/pen/Main.java
```

Run:

```bash
java -cp out com.lld.pen.Main
```

The `-d out` flag places compiled `.class` files in a separate `out/` directory, keeping source and bytecode apart.

## UML Class Diagram

![Class Diagram](class-diagram.png)
