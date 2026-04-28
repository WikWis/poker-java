package game.engine;

import game.player.Player;
import game.view.GameView;
import poker.deck.StandardDeck;
import poker.deck.base.Deck;
import poker.shuffle.BaseShuffle;

public class GameEngine {

    public final GameView view;
    public final Deck deck;

    public GameEngine(GameView view) {
        this.view = view;
        this.deck = new StandardDeck(Deck.ShortDeck);
    }

    public void run() {

        view.printStartGameMessage();

        view.printDeck("Talia:\n", deck);
        deck.shuffle(new BaseShuffle());
        view.printDeck("Po tasowaniu:\n", deck);

        Player player1 = view.getPlayer();
        Player player2 = view.getPlayer();

        Dealer.deal(deck, player1, player2, 5);

        view.printPlayerHand(player1);
        view.printPlayerHand(player2);

    }
}
