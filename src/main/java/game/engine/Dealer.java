package game.engine;

import game.player.Player;
import poker.deck.base.Deck;

public class Dealer {

    public static void deal(Deck deck, Player player1, Player player2, int cardLimit) {
        for (int i = 0; i < cardLimit; i++) {
            player1.takeCard(deck.draw());
            player2.takeCard(deck.draw());
        }
    }

}
