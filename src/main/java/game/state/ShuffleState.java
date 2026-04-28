package game.state;

import game.engine.GameEngine;
import game.state.base.GameState;
import poker.shuffle.BaseShuffle;

public class ShuffleState implements GameState {
    @Override
    public void enter(GameEngine game) {

        game.view().printDeck("Talia:\n", game.deck());
        game.deck().shuffle(new BaseShuffle());
        game.view().printDeck("Po tasowaniu:\n", game.deck());
        System.out.print("\n");

        game.setState(new InitPlayerState());
    }
}
