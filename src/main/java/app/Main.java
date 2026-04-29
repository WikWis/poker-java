package app;

import game.engine.GameEngine;
import game.engine.PlayerManager;
import game.view.GameView;
import poker.deck.StandardDeck;
import poker.deck.base.Deck;

public class Main {
    static void main() {

        GameEngine engine = GameEngine.builder()
                .playerManager(new PlayerManager())
                .view(new GameView())
                .deck(new StandardDeck(Deck.ShortDeck))
                .build();

        engine.start();
    }
}
