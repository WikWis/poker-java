package game.player;

import poker.card.Card;
import poker.card.CardComparator;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public record Player(String name, Set<Card> hand) {

    public Player(String name) {
        this(name, new TreeSet<>(new CardComparator()));
    }

    public void takeCard(Card card) {
        hand.add(card);
    }

    public void exchangeCard(int id, Card newCard) {
        List<Card> handList = hand.stream().sorted(new CardComparator()).toList();
        Card card = handList.get(id - 1);
        hand.remove(card);
        hand.add(newCard);
    }

}
