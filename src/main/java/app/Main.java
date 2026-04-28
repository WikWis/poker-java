package app;

import game.engine.GameEngine;
import game.engine.PlayerManager;
import game.view.GameView;
import poker.deck.StandardDeck;
import poker.deck.base.Deck;

public class Main {
    static void main() {
        GameEngine engine = new GameEngine(new GameView(), new PlayerManager(new GameView()), new StandardDeck(Deck.ShortDeck));
        engine.start();
    }
}
