package game.state.flow;

import game.context.GameContext;
import game.state.base.GameState;
import game.state.diagnostic.PresentDeckState;
import game.state.opencards.ShuffleState;

public class SelectGameModeState implements GameState {
    @Override
    public void handle(GameContext context) {

        context.view().printGameModeList();
        GameMode gameMode = context.view().getGameMode();

        if (gameMode.equals(GameMode.OPEN_CARDS)) {
            context.setState(new ShuffleState());
            return;
        }

        if (gameMode.equals(GameMode.DIAGNOSTICS)) {
            context.setState(new PresentDeckState());
        }

    }
}
