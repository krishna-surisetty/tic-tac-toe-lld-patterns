# Tic-Tac-Toe LLD With Strategy, Factory, and Observer

This mini-project shows how three common design patterns can appear in a Tic-Tac-Toe low-level design:

- `Strategy`: the game delegates win-checking to a pluggable algorithm.
- `Factory`: player creation is centralized instead of scattered across the code.
- `Observer`: external listeners react to moves and game results without tightly coupling to game logic.

## Why These Patterns Show Up In LLD Interviews

Tic-Tac-Toe is simple enough to explain quickly, but still lets you demonstrate:

- clean separation of concerns
- extensibility without changing core game flow
- loose coupling between game state and side effects

In this project:

- `TicTacToeGame` controls turn order and overall rules.
- `WinningStrategy` decides whether a move wins the game.
- `PlayerFactory` creates players.
- `GameObserver` implementations listen for move and game-over events.

## Project Structure

```text
src/com/example/tictactoe
├── App.java
├── factory
│   ├── DefaultPlayerFactory.java
│   └── PlayerFactory.java
├── game
│   └── TicTacToeGame.java
├── model
│   ├── Board.java
│   ├── GameResult.java
│   ├── Move.java
│   ├── Player.java
│   └── Symbol.java
├── observer
│   ├── ConsoleLoggerObserver.java
│   ├── GameObserver.java
│   └── StatsObserver.java
└── strategy
    ├── RowColumnDiagonalWinningStrategy.java
    └── WinningStrategy.java
```

## Viewing UML Diagrams

The UML sections below use Mermaid fenced code blocks. GitHub renders them automatically, but some local Markdown previews show them as plain text unless Mermaid support is installed.

For VS Code, use the free `Markdown Preview Mermaid Support` extension. This workspace recommends it through `.vscode/extensions.json`.

## 1. Strategy Pattern

### Intent

Encapsulate interchangeable behavior and make it easy to swap algorithms.

### In Tic-Tac-Toe

Instead of hardcoding win logic directly inside `TicTacToeGame`, the game calls a `WinningStrategy`.

That means later you can add:

- larger boards
- different win rules
- optimized strategies

without rewriting the whole game engine.

### UML

```mermaid
classDiagram
    class TicTacToeGame {
        -Board board
        -WinningStrategy winningStrategy
        +makeMove(int row, int col) GameResult
    }

    class WinningStrategy {
        <<interface>>
        +isWinningMove(Board board, Move move) boolean
    }

    class RowColumnDiagonalWinningStrategy {
        +isWinningMove(Board board, Move move) boolean
    }

    TicTacToeGame --> WinningStrategy : uses
    RowColumnDiagonalWinningStrategy ..|> WinningStrategy
```

### Key Code

```java
public interface WinningStrategy {
    boolean isWinningMove(Board board, Move move);
}
```

```java
if (winningStrategy.isWinningMove(board, move)) {
    return GameResult.win(player);
}
```

## 2. Factory Pattern

### Intent

Centralize object creation so client code does not need to know construction details.

### In Tic-Tac-Toe

Instead of creating `Player` objects everywhere with `new Player(...)`, the application asks a `PlayerFactory`.

This helps when:

- different player types are introduced
- creation rules become more complex
- validation needs to happen in one place

### UML

```mermaid
classDiagram
    class App {
        +main(String[] args) void
    }

    class PlayerFactory {
        <<interface>>
        +createPlayer(String name, Symbol symbol) Player
    }

    class DefaultPlayerFactory {
        +createPlayer(String name, Symbol symbol) Player
    }

    class Player {
        -String name
        -Symbol symbol
    }

    App --> PlayerFactory : uses
    DefaultPlayerFactory ..|> PlayerFactory
    PlayerFactory --> Player : creates
```

### Key Code

```java
public interface PlayerFactory {
    Player createPlayer(String name, Symbol symbol);
}
```

```java
Player player1 = factory.createPlayer("Alice", Symbol.X);
Player player2 = factory.createPlayer("Bob", Symbol.O);
```

## 3. Observer Pattern

### Intent

Define a one-to-many relationship so when one object changes state, dependent objects are notified automatically.

### In Tic-Tac-Toe

The game engine should not be responsible for printing logs, collecting stats, or updating UIs directly.

Instead:

- `TicTacToeGame` publishes events
- `ConsoleLoggerObserver` prints game activity
- `StatsObserver` tracks move counts and final result

### UML

```mermaid
classDiagram
    class TicTacToeGame {
        -List~GameObserver~ observers
        +addObserver(GameObserver observer) void
        +makeMove(int row, int col) GameResult
    }

    class GameObserver {
        <<interface>>
        +onMove(Move move, Board board) void
        +onGameOver(GameResult result, Board board) void
    }

    class ConsoleLoggerObserver
    class StatsObserver

    TicTacToeGame --> GameObserver : notifies
    ConsoleLoggerObserver ..|> GameObserver
    StatsObserver ..|> GameObserver
```

## Overall UML

```mermaid
classDiagram
    class App

    class TicTacToeGame {
        -Board board
        -List~Player~ players
        -List~GameObserver~ observers
        -WinningStrategy winningStrategy
        -int currentTurn
        +addObserver(GameObserver observer) void
        +makeMove(int row, int col) GameResult
        +getBoard() Board
    }

    class Board {
        -Symbol[][] cells
        +placeMove(Move move) void
        +isCellEmpty(int row, int col) boolean
        +isFull() boolean
        +getSymbol(int row, int col) Symbol
    }

    class Player {
        -String name
        -Symbol symbol
    }

    class Move {
        -Player player
        -int row
        -int col
    }

    class GameResult {
        -boolean gameOver
        -boolean win
        -boolean draw
        -Player winner
    }

    class WinningStrategy {
        <<interface>>
        +isWinningMove(Board board, Move move) boolean
    }

    class RowColumnDiagonalWinningStrategy

    class PlayerFactory {
        <<interface>>
        +createPlayer(String name, Symbol symbol) Player
    }

    class DefaultPlayerFactory

    class GameObserver {
        <<interface>>
        +onMove(Move move, Board board) void
        +onGameOver(GameResult result, Board board) void
    }

    class ConsoleLoggerObserver
    class StatsObserver

    App --> PlayerFactory
    App --> TicTacToeGame
    TicTacToeGame --> Board
    TicTacToeGame --> Player
    TicTacToeGame --> WinningStrategy
    TicTacToeGame --> GameObserver
    TicTacToeGame --> Move
    TicTacToeGame --> GameResult
    RowColumnDiagonalWinningStrategy ..|> WinningStrategy
    DefaultPlayerFactory ..|> PlayerFactory
    ConsoleLoggerObserver ..|> GameObserver
    StatsObserver ..|> GameObserver
    PlayerFactory --> Player
    Move --> Player
```

## How The Patterns Work Together

Flow of control:

1. `App` uses the factory to create players.
2. `App` creates the game with a winning strategy.
3. `App` registers observers.
4. Each move is applied to the board.
5. The game asks the strategy if that move won.
6. The game notifies observers after moves and when the game ends.

## How To Compile And Run

From `/Users/krishna/Downloads/tic-tac-toe-lld-patterns`:

```bash
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp out com.example.tictactoe.App
```

## Interview-Friendly Summary

- Use `Strategy` when behavior may vary.
- Use `Factory` when object creation should be centralized.
- Use `Observer` when side effects should stay decoupled from core logic.

For Tic-Tac-Toe, a simple way to remember it is:

- `Factory` builds the players.
- `Strategy` decides who wins.
- `Observer` reacts to what happened.
