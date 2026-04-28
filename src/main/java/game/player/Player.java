package game.player;

import poker.card.Card;
import poker.card.comparator.CardComparator;

import java.util.Set;
import java.util.TreeSet;

public record Player(String name, Set<Card> hand) {

    public Player(String name) {
        this(name, new TreeSet<>(new CardComparator()));
    }

    public void takeCard(Card card) {
        hand.add(card);
    }

    public void exchangeCard(Card oldCard, Card newCard) {
        hand.remove(oldCard);
        hand.add(newCard);
    }

}
