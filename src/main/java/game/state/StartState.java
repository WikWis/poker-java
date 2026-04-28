package game.state;

import game.engine.GameEngine;
import game.state.base.GameState;

public class StartState implements GameState {
    @Override
    public void enter(GameEngine game) {
        game.view().printStartGameMessage();

        game.setState(new ShuffleState());
    }
}
