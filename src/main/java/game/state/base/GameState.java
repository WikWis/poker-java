package game.state.base;

import game.context.GameContext;

public interface GameState {
    void handle(GameContext context);
}
