package game.state.standard;

import game.context.GameContext;
import game.state.base.GameState;

public class StartGame implements GameState {
    @Override
    public void handle(GameContext context) {
        context.view().printStartGameMessage();

        context.setState(new InitializePlayerData());
    }
}
