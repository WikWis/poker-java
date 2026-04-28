package app;

import poker.card.Card;
import poker.card.Rank;
import poker.card.Suit;
import poker.card.FaceCard;

public class Main {
    static void main() {
        Card card = new Card(Suit.Hearts, FaceCard.ACE, Rank.ACE);
        System.out.println(card);
        System.out.println(card.rank().value);
    }
}
