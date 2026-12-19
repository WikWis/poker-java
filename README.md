# ♠️ Poker Java

A simple two-player poker game built with Java using the State design pattern. Players can exchange cards, compare their hands, and determine the winner directly in the terminal.

## ✨ Technologies

- `Java 25`
- `Maven`

## 🚀 Features

- Two-player gameplay
- Deck shuffling and card dealing
- Interactive card exchange
- Automatic poker hand evaluation
- Winner determination
- Diagnostic mode for testing specific hands
- Game flow managed using the State design pattern

## 📍 The Process

I created this game as part of a university laboratory assignment. Although the main goal of the assignment was different, I wanted to take this opportunity to learn and implement the **State design pattern**.

I created a `GameState` interface that represents a particular stage of the game. Each stage is implemented as a separate class, such as`StartGame`, `EvaluateGameResult` or `EndGame`.

Each state implements the `handle(GameContext context)` method, which contains the logic specific to that stage of the game. Once its task is completed, the state determines the next step by calling `context.setState()`.

The `GameContext` stores the current state and shared resources, such as the deck, player manager and game view. Whenever the state changes, the context automatically invokes the `handle()` method of the new state.

This approach allowed me to separate the logic of individual game stages and made it easier to introduce alternative game flows, such as the diagnostic mode.

### 🔀 Game State Transitions

![](./img/state-transitions.png)

## 🚦 Running the Project

```bash
# Clone project (alternatively you can download zip)
git clone https://github.com/WikWis/poker-java.git poker-java
cd poker-java

# Set up project (you need to h)
mvn clean package

# Run project
java -jar target/poker-0.0.1.jar
```

## 🎞️ Preview

![](./img/preview.png)
