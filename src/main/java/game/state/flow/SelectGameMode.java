package game.state.flow;

import game.context.GameContext;
import game.state.base.GameState;
import game.state.diagnostic.PresentDeck;
import game.state.opencards.ShuffleDeck;

public class SelectGameMode implements GameState {
    @Override
    public void handle(GameContext context) {

        context.view().printGameModeList();
        GameMode gameMode = context.view().getGameMode();

        if (gameMode.equals(GameMode.OPEN_CARDS)) {
            context.setState(new ShuffleDeck());
            return;
        }

        if (gameMode.equals(GameMode.DIAGNOSTICS)) {
            context.setState(new PresentDeck());
        }

    }
}
