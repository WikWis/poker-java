package game.engine;

import game.state.StartState;
import game.state.base.GameState;
import game.view.GameView;
import poker.deck.base.Deck;

public class GameEngine {

    private final GameView view;
    private final PlayerManager playerManager;
    private final Deck deck;

    private GameState state;

    public GameEngine(GameView view, PlayerManager playerManager, Deck deck) {
        this.view = view;
        this.playerManager = playerManager;
        this.deck = deck;

        this.state = new StartState();
    }

    public void start() {
        state.enter(this);
    }

    public void setState(GameState newState) {
        this.state = newState;
        this.state.enter(this);
    }

    public GameView view() {
        return view;
    }

    public Deck deck() {
        return deck;
    }

    public PlayerManager playerManager() {
        return playerManager;
    }

}
