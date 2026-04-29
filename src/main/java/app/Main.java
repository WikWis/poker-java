package app;

import game.engine.PokerGameEngine;
import game.context.PlayerManager;
import game.context.GameView;
import poker.deck.ShortDeck;

public class Main {
    static void main() {

        PokerGameEngine game = PokerGameEngine.builder()
                .playerManager(new PlayerManager())
                .view(new GameView())
                .deck(new ShortDeck())
                .build();

        game.run();
    }
}
