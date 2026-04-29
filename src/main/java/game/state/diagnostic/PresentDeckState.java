package game.state.diagnostic;

import game.context.GameContext;
import game.state.base.GameState;

public class PresentDeckState implements GameState {
    @Override
    public void handle(GameContext context) {

        context.view().printDeck("\nTalia:\n", context.deck());

        context.setState(new CardDistributionState());
    }
}
