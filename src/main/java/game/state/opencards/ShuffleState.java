package game.state.opencards;

import game.state.base.GameState;
import game.context.GameContext;
import poker.shuffle.StandardShuffle;

public class ShuffleState implements GameState {
    @Override
    public void handle(GameContext context) {

        context.view().printDeck("\nTalia:\n", context.deck());
        context.deck().shuffle(new StandardShuffle());
        context.view().printDeck("Po tasowaniu:\n", context.deck());
        System.out.print("\n");

        context.setState(new DealingState());
    }
}
