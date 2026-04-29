package game.context;

import game.state.base.GameState;
import poker.deck.Deck;

public class GameContext {

    private final GameView view;
    private final PlayerManager playerManager;
    private final Deck deck;

    private GameState currentState;

    public GameContext(GameView view, PlayerManager playerManager, Deck deck) {
        this.view = view;
        this.playerManager = playerManager;
        this.deck = deck;
    }

    public void setState(GameState newState) {
        this.currentState = newState;
        this.currentState.handle(this);
    }

    public GameView view() {
        return view;
    }

    public PlayerManager playerManager() {
        return playerManager;
    }

    public Deck deck() {
        return deck;
    }
}
