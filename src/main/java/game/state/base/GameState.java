package game.state.base;

import game.engine.GameEngine;

public interface GameState {
    void handle(GameEngine game);
}
