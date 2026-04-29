package game.state;

import game.engine.GameEngine;
import game.state.base.GameState;

public class EndState implements GameState {
    @Override
    public void handle(GameEngine game) {
        System.out.println("\nGra zakończona!");
    }
}
