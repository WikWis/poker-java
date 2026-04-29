package game.state;

import game.state.base.GameState;
import game.context.GameContext;

public class StartState implements GameState {
    @Override
    public void handle(GameContext context) {
        context.view().printStartGameMessage();

        context.setState(new InitPlayerState());
    }
}
