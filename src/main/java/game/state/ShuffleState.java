package game.state;

import game.engine.GameEngine;
import game.state.base.GameState;
import poker.shuffle.StandardShuffle;

public class ShuffleState implements GameState {
    @Override
    public void handle(GameEngine game) {

        game.view().printDeck("\nTalia:\n", game.deck());
        game.deck().shuffle(new StandardShuffle());
        game.view().printDeck("Po tasowaniu:\n", game.deck());
        System.out.print("\n");

        game.setState(new DealingState());
    }
}
