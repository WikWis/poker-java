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

    private GameEngine(Builder builder) {
        this.view = builder.view;
        this.playerManager = builder.playerManager;
        this.deck = builder.deck;

        this.state = new StartState();
    }

    public void start() {
        state.handle(this);
    }

    public void setState(GameState newState) {
        this.state = newState;
        this.state.handle(this);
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

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {

        private GameView view;
        private PlayerManager playerManager;
        private Deck deck;

        public Builder view(GameView view) {
            this.view = view;
            return this;
        }

        public Builder playerManager(PlayerManager playerManager) {
            this.playerManager = playerManager;
            return this;
        }

        public Builder deck(Deck deck) {
            this.deck = deck;
            return this;
        }

        public GameEngine build() {

            if (atLeastOnFieldNull()) {
                throw new IllegalStateException("All fields must be set");
            }

            return new GameEngine(this);
        }

        private boolean atLeastOnFieldNull() {
            return this.view == null || this.playerManager == null || this.deck == null;
        }

    }

}
