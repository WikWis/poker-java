package game.engine;

import game.context.PlayerManager;
import game.state.standard.StartState;
import game.context.GameContext;
import game.context.GameView;
import poker.deck.Deck;

public class PokerGameEngine {

    private final GameContext gameContext;

    private PokerGameEngine(Builder builder) {
        GameView view = builder.view;
        PlayerManager playerManager = builder.playerManager;
        Deck deck = builder.deck;

        this.gameContext = new GameContext(view, playerManager, deck);
    }

    public void run() {
        gameContext.setState(new StartState());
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

        public PokerGameEngine build() {

            if (atLeastOnFieldNull()) {
                throw new IllegalStateException("All fields must be set");
            }

            return new PokerGameEngine(this);
        }

        private boolean atLeastOnFieldNull() {
            return this.view == null || this.playerManager == null || this.deck == null;
        }

    }

}
