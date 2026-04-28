package app;

import poker.card.Card;
import poker.card.Rank;
import poker.card.Suit;
import poker.card.FaceCard;
import poker.deck.StandardDeck;
import poker.deck.base.Deck;
import poker.shuffle.BaseShuffle;

import java.util.List;

public class Main {
    static void main() {

        // Card TEST
        Card card = new Card(Suit.HEARTS, FaceCard.ACE, Rank.ACE);
        System.out.println(card);
        System.out.println(card.rank().value);

        // Deck TEST
        Deck deck = new StandardDeck(Deck.ShortDeck);

        System.out.println(deck);
        Card cardDrawn = deck.draw();
        System.out.println(deck);
        List<Card> cardList = deck.draw(3);
        System.out.println(deck);
        deck.shuffle(new BaseShuffle());
        System.out.println(deck);

    }
}
