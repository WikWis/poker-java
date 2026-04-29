package game.state.standard;

import game.state.base.GameState;
import game.context.GameContext;

public class EndState implements GameState {
    @Override
    public void handle(GameContext context) {
        System.out.println("\nGra zakończona!");
    }
}
